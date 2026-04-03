import React from 'react';
import { Link } from 'react-router-dom';
import { authService } from '../services/apiService';

export const HomePage = () => {
  const isAuthenticated = authService.isAuthenticated();
  const user = authService.getCurrentUser();

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-blue-100">
      {/* Hero Section */}
      <div className="max-w-6xl mx-auto px-4 py-16 sm:py-24">
        <div className="text-center mb-20">
          <h1 className="text-5xl sm:text-6xl font-bold text-gray-900 mb-6">
            🍽️ Daily Menu Voting System
          </h1>
          <p className="text-xl sm:text-2xl text-gray-700 mb-4 max-w-3xl mx-auto">
            Vote for your favorite dishes for breakfast, lunch, and dinner.
            Make your voice heard and help shape the daily menu!
          </p>
        </div>

        {/* Three Main Sections */}
        <div className="grid md:grid-cols-2 gap-8 mb-16">
          {/* USER SECTION */}
          <div className="bg-white rounded-lg shadow-lg p-8 transform hover:scale-105 transition border-2 border-green-500">
            <div className="text-5xl mb-4">👤</div>
            <h2 className="text-2xl font-bold text-gray-800 mb-3">User Voting</h2>
            <p className="text-gray-600 mb-6">
              Vote for your favorite dishes. One vote per meal per day. See live results!
            </p>
         
            {isAuthenticated && user?.role === 'USER' ? (
              <Link
                to="/dashboard"
                className="w-full block text-center bg-green-500 hover:bg-green-600 text-white font-bold py-2 px-4 rounded-lg transition"
              >
                Go to Voting →
              </Link>
            ) : !isAuthenticated ? (
              <>
                <Link
                  to="/register"
                  className="w-full block text-center bg-green-500 hover:bg-green-600 text-white font-bold py-2 px-4 rounded-lg transition mb-2"
                >
                  Register to Vote
                </Link>
                <p className="text-sm text-gray-600 text-center block">
                  Already registered?{' '}
                  <Link to="/login" className="text-green-600 hover:underline font-bold">
                    Login here
                  </Link>
                </p>
              </>
            ) : (
              <div className="p-2 bg-yellow-100 border border-yellow-400 rounded text-sm text-yellow-800">
                Switch to a user account to access voting.
              </div>
            )}
          </div>

          {/* ADMIN SECTION */}
          <div className="bg-white rounded-lg shadow-lg p-8 transform hover:scale-105 transition border-2 border-red-500">
            <div className="text-5xl mb-4">🏢</div>
            <h2 className="text-2xl font-bold text-gray-800 mb-3">Restaurant Admin</h2>
            <p className="text-gray-600 mb-6">
              Manage menu dishes, set voting times, and view detailed voting results.
            </p>
            <span className="inline-block bg-red-500 text-white text-xs font-bold px-3 py-1 rounded-full mb-4">
              FOR ADMINS
            </span>
            {isAuthenticated && user?.role === 'ADMIN' ? (
              <Link
                to="/admin"
                className="w-full block text-center bg-red-500 hover:bg-red-600 text-white font-bold py-2 px-4 rounded-lg transition"
              >
                Go to Admin Panel →
              </Link>
            ) : !isAuthenticated ? (
              <>
                <Link
                  to="/login"
                  className="w-full block text-center bg-red-500 hover:bg-red-600 text-white font-bold py-2 px-4 rounded-lg transition mb-2"
                >
                  Login as Admin
                </Link>
                <p className="text-sm text-gray-600 text-center block">
                  New to admin?{' '}
                  <Link to="/register" className="text-red-600 hover:underline font-bold">
                    Request access
                  </Link>
                </p>
              </>
            ) : (
              <div className="p-2 bg-yellow-100 border border-yellow-400 rounded text-sm text-yellow-800">
                You don't have admin access.
              </div>
            )}
          </div>
        </div>

        {/* Features Section */}
        <div className="bg-white rounded-lg shadow-lg p-12 mb-16">
          <h2 className="text-4xl font-bold text-gray-800 mb-12 text-center">Key Features</h2>
          <div className="grid md:grid-cols-3 gap-8">
            <div className="text-center">
              <div className="text-4xl mb-4">🗳️</div>
              <h3 className="text-xl font-bold text-gray-800 mb-3">Easy Voting</h3>
              <p className="text-gray-600">
                Vote for your favorite dishes with one click. One vote per meal per day.
              </p>
            </div>

            <div className="text-center">
              <div className="text-4xl mb-4">📊</div>
              <h3 className="text-xl font-bold text-gray-800 mb-3">Live Results</h3>
              <p className="text-gray-600">
                See live vote counts and watch which dishes are winning in real-time.
              </p>
            </div>

            <div className="text-center">
              <div className="text-4xl mb-4">⏰</div>
              <h3 className="text-xl font-bold text-gray-800 mb-3">Time-Based Voting</h3>
              <p className="text-gray-600">
                Voting opens and closes at set times for each meal to ensure fairness.
              </p>
            </div>
          </div>
        </div>

        {/* How It Works Section */}
        <div className="bg-white rounded-lg shadow-lg p-12">
          <h2 className="text-4xl font-bold text-gray-800 mb-12 text-center">How It Works</h2>
          <div className="grid md:grid-cols-4 gap-6 mb-8">
            <div className="text-center">
              <div className="bg-blue-600 text-white rounded-full w-16 h-16 flex items-center justify-center mx-auto mb-4 text-2xl font-bold">
                1
              </div>
              <h3 className="font-bold text-gray-800 mb-2">Register</h3>
              <p className="text-sm text-gray-600">Create your account</p>
            </div>

            <div className="text-center">
              <div className="bg-blue-600 text-white rounded-full w-16 h-16 flex items-center justify-center mx-auto mb-4 text-2xl font-bold">
                2
              </div>
              <h3 className="font-bold text-gray-800 mb-2">View Menu</h3>
              <p className="text-sm text-gray-600">See today's dishes</p>
            </div>

            <div className="text-center">
              <div className="bg-blue-600 text-white rounded-full w-16 h-16 flex items-center justify-center mx-auto mb-4 text-2xl font-bold">
                3
              </div>
              <h3 className="font-bold text-gray-800 mb-2">Vote</h3>
              <p className="text-sm text-gray-600">Choose your favoritefor each meal</p>
            </div>

            <div className="text-center">
              <div className="bg-blue-600 text-white rounded-full w-16 h-16 flex items-center justify-center mx-auto mb-4 text-2xl font-bold">
                4
              </div>
              <h3 className="font-bold text-gray-800 mb-2">See Results</h3>
              <p className="text-sm text-gray-600">Watch voting unfold</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};
