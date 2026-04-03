import React, { useState } from 'react';
import { votingService } from '../services/apiService';

export const MealCard = ({ meal, dishes, onVote }) => {
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [userVotedDishId, setUserVotedDishId] = useState(null);

  const mealDishes = dishes.filter(d => d.mealType === meal.type);

  const handleVote = async (dishId) => {
    setLoading(true);
    setError(null);
    try {
      const response = await votingService.castVote(dishId);
      if (response.success) {
        setUserVotedDishId(dishId);
        onVote(dishId);
      } else {
        setError(response.message);
      }
    } catch (err) {
      setError('Failed to cast vote. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="bg-white rounded-lg shadow-md p-6 my-4">
      <h2 className="text-2xl font-bold text-gray-800 mb-4 flex items-center">
        <span className="mr-2">{meal.icon}</span>
        {meal.label}
      </h2>

      {error && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
          {error}
        </div>
      )}

      <div className="space-y-3">
        {mealDishes.length > 0 ? (
          mealDishes.map(dish => (
            <div
              key={dish.id}
              className={`border rounded-lg p-4 flex justify-between items-center transition ${
                userVotedDishId === dish.id
                  ? 'border-green-500 bg-green-50'
                  : dish.hasUserVoted
                  ? 'border-blue-500 bg-blue-50'
                  : 'border-gray-300 hover:border-blue-500'
              }`}
            >
              <div className="flex-1">
                <h3 className="font-semibold text-gray-800">{dish.name}</h3>
                {dish.description && (
                  <p className="text-sm text-gray-600">{dish.description}</p>
                )}
              </div>

              <div className="flex items-center space-x-4">
                <div className="text-center">
                  <div className="text-2xl font-bold text-blue-600">
                    {dish.voteCount}
                  </div>
                  <div className="text-xs text-gray-600">votes</div>
                </div>

                {dish.hasUserVoted ? (
                  <span className="bg-green-500 text-white px-4 py-2 rounded font-medium">
                    ✓ Voted
                  </span>
                ) : (
                  <button
                    onClick={() => handleVote(dish.id)}
                    disabled={loading}
                    className="bg-blue-500 hover:bg-blue-600 disabled:bg-gray-400 text-white px-4 py-2 rounded font-medium transition"
                  >
                    {loading ? 'Voting...' : 'Vote'}
                  </button>
                )}
              </div>
            </div>
          ))
        ) : (
          <p className="text-gray-500 text-center py-4">
            No dishes available for this meal
          </p>
        )}
      </div>
    </div>
  );
};
