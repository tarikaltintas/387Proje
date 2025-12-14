import React, { useEffect, useState } from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import axios from 'axios';

// --- HOME BİLEŞENİ (TASARIMLI) ---
function Home() {
  const [posts, setPosts] = useState([]);

  useEffect(() => {
    // Backend'den veri çek
    axios.get('http://localhost:8080/api/posts')
      .then(response => {
        console.log("Veri geldi:", response.data);
        setPosts(response.data);
      })
      .catch(error => {
        console.error("Hata:", error);
      });
  }, []);

  return (
    <div className="font-display bg-background-light dark:bg-background-dark min-h-screen">
      {/* Header */}
      <header className="p-4 border-b border-gray-200 flex justify-between items-center bg-white shadow-sm">
        <h1 className="text-2xl font-black text-primary tracking-tight">Blogify</h1>
        <nav className="hidden md:flex gap-6 text-sm font-medium text-gray-600">
            <a href="/" className="hover:text-primary transition">Anasayfa</a>
            <a href="#" className="hover:text-primary transition">Hakkımızda</a>
            <a href="#" className="hover:text-primary transition">İletişim</a>
        </nav>
      </header>

      {/* Main Content */}
      <main className="max-w-6xl mx-auto p-6">
        
        {/* Hero Section */}
        <section className="relative mb-12 bg-gray-900 text-white rounded-2xl p-12 text-center overflow-hidden shadow-xl">
            {/* Arka plan resmi */}
            <div className="absolute inset-0 opacity-40 bg-[url('https://images.unsplash.com/photo-1499750310159-52f0f834631b?q=80&w=2070')] bg-cover bg-center"></div>
            
            <div className="relative z-10">
                <h2 className="text-5xl font-black mb-4 tracking-tight">Düşüncelerini Paylaş</h2>
                <p className="text-gray-300 text-lg max-w-2xl mx-auto">Teknoloji, yaşam ve gelecek hakkında en güncel yazıları keşfet.</p>
            </div>
        </section>

        {/* Blog Posts List */}
        <div className="flex items-center justify-between mb-8">
            <h3 className="text-2xl font-bold text-gray-800">Son Yazılar</h3>
            <span className="text-sm text-gray-500">{posts.length} yazı listelendi</span>
        </div>
        
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
          {posts.length === 0 ? (
            <div className="col-span-3 text-center py-20 bg-white rounded-xl shadow-sm border border-gray-100">
                <p className="text-gray-500 text-lg">⏳ Yazılar yükleniyor veya henüz hiç yazı yok...</p>
                <p className="text-xs text-gray-400 mt-2">(Backend'in çalıştığından emin misin?)</p>
            </div>
          ) : (
            posts.map((post) => (
              <div key={post.postId} className="group bg-white rounded-xl shadow-sm hover:shadow-xl transition-all duration-300 overflow-hidden border border-gray-100 flex flex-col h-full">
                <div className="h-48 overflow-hidden relative">
                    <img 
                    src={post.featuredImg || "https://images.unsplash.com/photo-1432821596592-e2c18b78144f?q=80&w=2070"} 
                    alt={post.title} 
                    className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
                    />
                    <div className="absolute top-4 left-4">
                        <span className="px-3 py-1 bg-white/90 backdrop-blur-sm text-primary text-xs font-bold rounded-full uppercase tracking-wider shadow-sm">
                            {post.category ? post.category.name : "Genel"}
                        </span>
                    </div>
                </div>
                
                <div className="p-6 flex flex-col flex-grow">
                  <h4 className="text-xl font-bold mb-3 text-gray-900 group-hover:text-primary transition-colors">{post.title}</h4>
                  <p className="text-gray-600 text-sm line-clamp-3 leading-relaxed mb-4 flex-grow">
                    {post.content}
                  </p>
                  
                  <div className="pt-4 border-t border-gray-100 flex justify-between items-center mt-auto">
                    <span className="text-xs text-gray-400 font-medium">Yazar: {post.author ? post.author.username : 'Admin'}</span>
                    <button className="text-sm font-bold text-primary hover:text-green-600 flex items-center gap-1">
                        Oku <span className="text-lg">→</span>
                    </button>
                  </div>
                </div>
              </div>
            ))
          )}
        </div>

      </main>
    </div>
  );
}

// --- ANA APP BİLEŞENİ ---
function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<Home />} />
      </Routes>
    </Router>
  );
}

export default App;