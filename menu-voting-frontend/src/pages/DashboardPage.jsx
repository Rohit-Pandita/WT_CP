import React, { useState, useEffect } from 'react';
import { dishService } from '../services/apiService';
import { MealCard } from '../components/MealCard';

export const DashboardPage = () => {
  const [dishes, setDishes] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const meals = [
    { type: 'BREAKFAST', label: 'Breakfast', icon: '🥞' },
    { type: 'LUNCH', label: 'Lunch', icon: '🍽️' },
    { type: 'DINNER', label: 'Dinner', icon: '🍜' },
  ];

  useEffect(() => {
    fetchDishes();
  }, []);

  const fetchDishes = async () => {
    setLoading(true);
    setError(null);
    try {
      const data = await dishService.getDishesForToday();
      setDishes(data);
    } catch (err) {
      setError('Failed to load dishes. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  const handleVote = (dishId) => {
    setDishes(dishes.map(dish => {
      if (dish.id === dishId) {
        return { ...dish, hasUserVoted: true, voteCount: dish.voteCount + 1 };
      }
      return dish;
    }));
  };

  if (loading) {
    return (
      <div className="flex justify-center items-center min-h-[calc(100vh-64px)]">
        <div className="text-xl text-gray-600">Loading dishes...</div>
      </div>
    );
  }

  return (
    <div className="min-h-[calc(100vh-64px)] bg-gradient-to-br from-green-50 to-blue-100 py-8">
      <div className="max-w-4xl mx-auto px-4">
        <div className="mb-8">
          <div className="flex items-center gap-3 mb-2">
            <span className="text-4xl">👤</span>
            <h1 className="text-4xl font-bold text-gray-800">User Voting Dashboard</h1>
          </div>
          <p className="text-gray-600 text-lg">Vote for your favorite dishes for today!</p>
          <div className="mt-3 inline-block bg-green-500 text-white px-3 py-1 rounded-full text-sm font-bold">
            ✓ Employee Access
          </div>
        </div>

        {error && (
          <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
            {error}
          </div>
        )}

        {dishes.length === 0 ? (
          <div className="bg-white rounded-lg shadow-md p-8 text-center">
            <p className="text-gray-600 text-lg">
              No dishes available for today. Check back later!
            </p>
          </div>
        ) : (
          meals.map(meal => (
            <MealCard
              key={meal.type}
              meal={meal}
              dishes={dishes}
              onVote={handleVote}
            />
          ))
        )}
      </div>
    </div>
  );
};
