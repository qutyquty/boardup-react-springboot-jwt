import React from 'react';
import { Container } from 'react-bootstrap';

import Header from '../Header/Header';
import Footer from '../Footer/Footer';

const Layout = ({ children }) => {
  return (
    <>
      <Header />
      <Container className='mt-4'>
        { children }
      </Container>
      <Footer />
    </>
  );
}

export default Layout;