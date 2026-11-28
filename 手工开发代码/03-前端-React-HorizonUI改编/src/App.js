import React from 'react';
import { ChakraProvider } from '@chakra-ui/react';
import { Routes, Route, Navigate } from 'react-router-dom';
import theme from 'theme/theme';
import AuthLayout from 'layouts/auth';
import AdminLayout from 'layouts/admin';
import { useAuth } from 'contexts/AuthContext';

function RequireAuth({ children }) {
  const { isLoggedIn } = useAuth();
  if (!isLoggedIn) {
    return <Navigate to="/login" replace />;
  }
  return children;
}

export default function App() {
  return (
    <ChakraProvider theme={theme}>
      <Routes>
        <Route path="/login" element={<AuthLayout />} />
        <Route
          path="/challenges"
          element={
            <RequireAuth>
              <AdminLayout />
            </RequireAuth>
          }
        />
        <Route path="*" element={<Navigate to="/challenges" replace />} />
      </Routes>
    </ChakraProvider>
  );
}
