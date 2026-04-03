import React, { useState } from 'react';
import { AdminDishForm } from '../components/AdminDishForm';

export const AdminPage = () => {
  const [activeTab, setActiveTab] = useState('dishes');
  const [dishes, setDishes] = useState([]);
  const [constraints, setConstraints] = useState([]);
  const [showDishForm, setShowDishForm] = useState(false);
  const [showConstraintForm, setShowConstraintForm] = useState(false);

  return (
    <div className="min-h-[calc(100vh-64px)] bg-gradient-to-br from-red-50 to-blue-100 py-8">
      <div className="max-w-6xl mx-auto px-4">
        <div className="mb-8">
          <div className="flex items-center gap-3 mb-2">
            <span className="text-4xl">🏢</span>
            <h1 className="text-4xl font-bold text-gray-800">Restaurant Admin Panel</h1>
          </div>
          <p className="text-gray-600 text-lg">Manage menu dishes, voting times, and view results</p>
          <div className="mt-3 inline-block bg-red-500 text-white px-3 py-1 rounded-full text-sm font-bold">
            ✓ Admin Only Access
          </div>
        </div>

        {/* Tab Navigation */}
        <div className="flex gap-4 mb-8 flex-wrap">
          <button
            onClick={() => setActiveTab('dishes')}
            className={`px-6 py-3 rounded-lg font-semibold transition ${
              activeTab === 'dishes'
                ? 'bg-red-600 text-white shadow-lg'
                : 'bg-white text-gray-800 hover:bg-gray-100'
            }`}
          >
            📋 Manage Dishes
          </button>
          <button
            onClick={() => setActiveTab('constraints')}
            className={`px-6 py-3 rounded-lg font-semibold transition ${
              activeTab === 'constraints'
                ? 'bg-red-600 text-white shadow-lg'
                : 'bg-white text-gray-800 hover:bg-gray-100'
            }`}
          >
            ⏰ Voting Times
          </button>
          <button
            onClick={() => setActiveTab('results')}
            className={`px-6 py-3 rounded-lg font-semibold transition ${
              activeTab === 'results'
                ? 'bg-red-600 text-white shadow-lg'
                : 'bg-white text-gray-800 hover:bg-gray-100'
            }`}
          >
            📊 Results
          </button>
        </div>

        {/* Dishes Tab */}
        {activeTab === 'dishes' && (
          <div className="bg-white rounded-lg shadow-lg p-8">
            <div className="flex justify-between items-center mb-6">
              <h2 className="text-2xl font-bold text-gray-800">📋 Manage Dishes</h2>
              <button
                onClick={() => setShowDishForm(!showDishForm)}
                className="bg-green-600 hover:bg-green-700 text-white font-bold py-2 px-6 rounded-lg transition"
              >
                {showDishForm ? '❌ Cancel' : '➕ Add Dish'}
              </button>
            </div>

            {showDishForm && (
              <div className="bg-gray-50 rounded-lg p-6 mb-6 border-2 border-green-500">
                <h3 className="text-lg font-bold text-gray-800 mb-4">Add New Dish</h3>
                <AdminDishForm onSuccess={() => setShowDishForm(false)} />
              </div>
            )}

            <div className="overflow-x-auto">
              <table className="w-full">
                <thead className="bg-gray-100">
                  <tr>
                    <th className="px-6 py-3 text-left font-semibold text-gray-800">Dish Name</th>
                    <th className="px-6 py-3 text-left font-semibold text-gray-800">Meal Type</th>
                    <th className="px-6 py-3 text-left font-semibold text-gray-800">Date</th>
                    <th className="px-6 py-3 text-left font-semibold text-gray-800">Votes</th>
                    <th className="px-6 py-3 text-left font-semibold text-gray-800">Actions</th>
                  </tr>
                </thead>
                <tbody>
                  {dishes.length === 0 ? (
                    <tr>
                      <td colSpan="5" className="px-6 py-4 text-center text-gray-600">
                        No dishes added yet. Click "Add Dish" to create one.
                      </td>
                    </tr>
                  ) : (
                    dishes.map(dish => (
                      <tr key={dish.id} className="border-t hover:bg-gray-50 transition">
                        <td className="px-6 py-3 font-semibold">{dish.name}</td>
                        <td className="px-6 py-3">
                          <span className="bg-blue-100 text-blue-800 px-3 py-1 rounded-full text-sm">
                            {dish.mealType}
                          </span>
                        </td>
                        <td className="px-6 py-3">{dish.menuDate}</td>
                        <td className="px-6 py-3 font-bold text-blue-600">{dish.voteCount}</td>
                        <td className="px-6 py-3">
                          <button className="text-red-600 hover:text-red-800 font-bold">Delete</button>
                        </td>
                      </tr>
                    ))
                  )}
                </tbody>
              </table>
            </div>
          </div>
        )}

        {/* Constraints Tab */}
        {activeTab === 'constraints' && (
          <div className="bg-white rounded-lg shadow-lg p-8">
            <div className="flex justify-between items-center mb-6">
              <h2 className="text-2xl font-bold text-gray-800">⏰ Voting Time Constraints</h2>
              <button
                onClick={() => setShowConstraintForm(!showConstraintForm)}
                className="bg-green-600 hover:bg-green-700 text-white font-bold py-2 px-6 rounded-lg transition"
              >
                {showConstraintForm ? '❌ Cancel' : '➕ Add Time'}
              </button>
            </div>

            {showConstraintForm && (
              <div className="bg-gray-50 rounded-lg p-6 mb-6 border-2 border-green-500">
                <h3 className="text-lg font-bold text-gray-800 mb-4">Set Voting Window</h3>
                <p className="text-gray-600">Constraint form will be added here</p>
              </div>
            )}

            <div className="space-y-4">
              {constraints.length === 0 && (
                <div className="bg-yellow-50 border-2 border-yellow-400 rounded-lg p-6 text-center">
                  <p className="text-yellow-800 font-semibold">No voting constraints set up yet</p>
                  <p className="text-yellow-700 text-sm mt-2">
                    Click "Add Time" to set voting windows for meals
                  </p>
                </div>
              )}
            </div>
          </div>
        )}

        {/* Results Tab */}
        {activeTab === 'results' && (
          <div className="bg-white rounded-lg shadow-lg p-8">
            <h2 className="text-2xl font-bold text-gray-800 mb-6">📊 Voting Results</h2>
            <div className="bg-blue-50 border-2 border-blue-400 rounded-lg p-6 text-center">
              <p className="text-blue-800 font-semibold">Results will be displayed here</p>
              <p className="text-blue-700 text-sm mt-2">
                View voting statistics, top dishes, and participation rates
              </p>
            </div>
          </div>
        )}
      </div>
    </div>
  );
};
