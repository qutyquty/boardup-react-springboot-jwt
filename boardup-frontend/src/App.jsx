import React from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';

import Header from './components/Header/Header';
import Footer from './components/Footer/Footer';
import Home from './pages/Home';
import Login from './pages/Login';
import Join from './pages/Join';
import User from './pages/User';
import About from './pages/About';
import Admin from './pages/Admin';
import LoginContextProvider from './contexts/LoginContextProvider';
import ProtectedRoute from './components/common/ProtectedRoute'

import './App.css';

const App = () => {
  return (
    <BrowserRouter>
      <LoginContextProvider>
        <div className='main-content'> {/** Navbar에 가려지지 않기 위해서 설정 */}
          <main>
            <Routes>
              <Route path="/" element={<Home />} />
              <Route path="/login" element={<Login />} />
              <Route path="/join" element={<Join />} />
              {/* <Route path="/user" element={<User />} /> */}
              <Route path='/user' element={
                <ProtectedRoute roles={['ROLE_USER']}>
                  <User />
                </ProtectedRoute>
              } />              
              <Route path='/about' element={<About />} />
              <Route path='/admin' element={
                <ProtectedRoute roles={['ROLE_ADMIN']}>
                  <Admin />
                </ProtectedRoute>
              } />
            </Routes>
          </main>
        </div>
      </LoginContextProvider>
    </BrowserRouter>
  );
}

export default App;
