import React, { useState } from 'react';
import { Link, useNavigate, useLocation } from 'react-router-dom';
import { authService } from '../services/apiService';

export const Navbar = () => {
  const navigate = useNavigate();
  const location = useLocation();
  const user = authService.getCurrentUser();
  const isAuthenticated = authService.isAuthenticated();
  const [showUserMenu, setShowUserMenu] = useState(false);

  const handleLogout = () => {
    authService.logout();
    navigate('/');
    setShowUserMenu(false);
  };

  const isAdminPath = location.pathname.includes('/admin');
  const isDashboardPath = location.pathname.includes('/dashboard');

  return (
    <nav className="bg-gradient-to-r from-blue-600 to-blue-800 shadow-lg sticky top-0 z-50">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex justify-between items-center h-16">
          {/* Logo */}
          <Link to="/" className="flex items-center space-x-2 hover:opacity-80">
            <span className="text-2xl">🍽️</span>
            <span className="text-white font-bold text-xl">Menu Voting</span>
          </Link>

          {/* Center - Role Indicator */}
          {isAuthenticated && (
            <div className="hidden md:flex items-center space-x-4">
              {user?.role === 'ADMIN' && (
                <span className="bg-red-500 text-white px-3 py-1 rounded-full text-xs font-bold">
                  🏢 RESTAURANT ADMIN
                </span>
              )}
              {user?.role === 'USER' && (
                <span className="bg-green-500 text-white px-3 py-1 rounded-full text-xs font-bold">
                  👤 USER
                </span>
              )}
            </div>
          )}

          {/* Right side - Navigation */}
          <div className="flex items-center space-x-4">
            {isAuthenticated && (
              <>
                {/* Quick Navigation */}
                {user?.role === 'ADMIN' ? (
                  <Link
                    to="/admin"
                    className={`px-3 py-2 rounded-md text-sm font-medium transition ${
                      isAdminPath
                        ? 'bg-white text-blue-600'
                        : 'text-white hover:bg-blue-700'
                    }`}
                  >
                    🏢 Admin Panel
                  </Link>
                ) : (
                  <Link
                    to="/dashboard"
                    className={`px-3 py-2 rounded-md text-sm font-medium transition ${
                      isDashboardPath
                        ? 'bg-white text-blue-600'
                        : 'text-white hover:bg-blue-700'
                    }`}
                  >
                    🗳️ Voting
                  </Link>
                )}

                {/* User Menu */}
                <div className="relative">
                  <button
                    onClick={() => setShowUserMenu(!showUserMenu)}
                    className="text-white hover:bg-blue-700 px-3 py-2 rounded-md text-sm font-medium transition flex items-center space-x-1"
                  >
                    <span>👤 {user?.name?.split(' ')[0]}</span>
                    <span>{showUserMenu ? '▲' : '▼'}</span>
                  </button>

                  {showUserMenu && (
                    <div className="absolute right-0 mt-2 w-48 bg-white rounded-lg shadow-xl z-50">
                      <div className="p-4 border-b">
                        <p className="text-sm font-semibold text-gray-800">{user?.name}</p>
                        <p className="text-xs text-gray-600">{user?.email}</p>
                        <p className="text-xs font-bold text-blue-600 mt-1">
                          Role: {user?.role}
                        </p>
                      </div>

                      <Link
                        to="/"
                        onClick={() => setShowUserMenu(false)}
                        className="block px-4 py-2 text-sm text-gray-700 hover:bg-gray-100"
                      >
                        🏠 Home
                      </Link>

                      <button
                        onClick={handleLogout}
                        className="w-full text-left px-4 py-2 text-sm text-red-600 hover:bg-red-50 border-t"
                      >
                        🚪 Logout
                      </button>
                    </div>
                  )}
                </div>
              </>
            )}
          </div>
        </div>
      </div>
    </nav>
  );
};
