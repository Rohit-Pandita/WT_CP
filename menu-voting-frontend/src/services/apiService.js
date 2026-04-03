import axiosInstance from './axiosConfig';

export const authService = {
  register: async (email, password, name) => {
    const response = await axiosInstance.post('/auth/register', {
      email,
      password,
      name,
    });
    return response.data;
  },

  login: async (email, password) => {
    const response = await axiosInstance.post('/auth/login', {
      email,
      password,
    });
    if (response.data.token) {
      localStorage.setItem('token', response.data.token);
      localStorage.setItem('user', JSON.stringify(response.data.user));
    }
    return response.data;
  },

  logout: () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  },

  getCurrentUser: () => {
    const user = localStorage.getItem('user');
    return user ? JSON.parse(user) : null;
  },

  getToken: () => {
    return localStorage.getItem('token');
  },

  isAuthenticated: () => {
    return !!localStorage.getItem('token');
  },
};

export const dishService = {
  getDishesForToday: async () => {
    const response = await axiosInstance.get('/dishes');
    return response.data;
  },

  getDishesForDate: async (date) => {
    const response = await axiosInstance.get(`/dishes/date/${date}`);
    return response.data;
  },

  getDishById: async (id) => {
    const response = await axiosInstance.get(`/dishes/${id}`);
    return response.data;
  },
};

export const votingService = {
  castVote: async (dishId) => {
    const response = await axiosInstance.post('/votes/cast', {
      dishId,
    });
    return response.data;
  },

  removeVote: async (voteId) => {
    const response = await axiosInstance.post(`/votes/remove/${voteId}`);
    return response.data;
  },

  checkUserVote: async (mealType) => {
    const response = await axiosInstance.get(`/votes/check/${mealType}`);
    return response.data;
  },
};

export const adminService = {
  createDish: async (dishData) => {
    const response = await axiosInstance.post('/admin/dishes/create', dishData);
    return response.data;
  },

  updateDish: async (id, dishData) => {
    const response = await axiosInstance.put(`/admin/dishes/${id}`, dishData);
    return response.data;
  },

  deleteDish: async (id) => {
    const response = await axiosInstance.delete(`/admin/dishes/${id}`);
    return response.data;
  },

  createConstraint: async (constraintData) => {
    const response = await axiosInstance.post('/admin/constraints/create', constraintData);
    return response.data;
  },

  updateConstraint: async (id, constraintData) => {
    const response = await axiosInstance.put(`/admin/constraints/${id}`, constraintData);
    return response.data;
  },

  deleteConstraint: async (id) => {
    const response = await axiosInstance.delete(`/admin/constraints/${id}`);
    return response.data;
  },

  getResults: async (date) => {
    const response = await axiosInstance.get(`/admin/results/${date}`);
    return response.data;
  },
};
