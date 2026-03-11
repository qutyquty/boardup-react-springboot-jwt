import React from 'react';
import { NavLink } from 'react-router-dom';
import { Container, Nav, Navbar, Button } from 'react-bootstrap';

import useAuth from '../../hooks/useAuth';

const Header = () => {

  const { isLogin, logout, hasRole } = useAuth();

  return (
    <header>
      <Navbar bg="dark" variant="dark" expand="lg" fixed="top">
        <Container>
          {/* 브랜드 로고 */}
          <Navbar.Brand href="/">BoardUp App</Navbar.Brand>

          {/* 햄버거 버튼 */}
          <Navbar.Toggle aria-controls="basic-navbar-nav" />

          {/* 메뉴 래핑 */}
          <Navbar.Collapse id="basic-navbar-nav">
            <Nav>
              <Nav.Link href="/">Home</Nav.Link>
            </Nav>
            {!isLogin ? (
              <>
                <Nav>
                  <Nav.Link as={NavLink} to="/login">로그인</Nav.Link>
                  <Nav.Link as={NavLink} to="/join">회원가입</Nav.Link>
                  <Nav.Link as={NavLink} to="/about">소개</Nav.Link>
                </Nav>
              </>              
            ) : (
              <>
                <Nav>
                  <Nav.Link as={NavLink} to="/user">마이 페이지</Nav.Link>
                  { hasRole('ROLE_ADMIN') && 
                    <Nav.Link as={NavLink} to="/admin">관리자</Nav.Link>
                  }
                </Nav>
                <Nav className='ms-auto'>
                  {/* <span className='me-3'>👤 {username} 님</span> */}
                  <Button variant='outline-danger' size='sm' onClick={ () => logout() }>
                    로그아웃
                  </Button>
                </Nav>
              </>
            )}
          </Navbar.Collapse>
        </Container>
      </Navbar>      
    </header>
  )
}

export default Header;