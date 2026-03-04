import React from 'react';
import { Container } from 'react-bootstrap';

import LoginForm from '../components/Login/LoginForm';

const Login = () => {
  return (
    <>
      <Container className='mt-4'>
        <LoginForm />
      </Container>
    </>
  );
}

export default Login;