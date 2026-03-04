import React, { useContext } from 'react';
import { Container, Row, Col, Card, Form, Button } from 'react-bootstrap';

import { LoginContext } from '../../contexts/LoginContextProvider';

const LoginForm = () => {

  // 📦 LoginContext - 🌞 Login 함수
  const { login } = useContext(LoginContext);

  const onLogin = (e) => {
    e.preventDefault();
    const form = e.target;
    const username = form.username.value;
    const password = form.password.value;

    login( username, password );
  }

  return (
    <Container className='mt-4'>
      <Row className='justify-content-center'>
        <Col md={6}>
          <Card>
            <Card.Body>
              <Card.Title className='text-center mb-4'>로그인</Card.Title>
              <Form onSubmit={ (e) => onLogin(e) }>
                <Form.Group className='mb-3'>
                  <Form.Label>아이디</Form.Label>
                  <Form.Control type='text' name='username'
                    placeholder='아이디 입력'
                    autoComplete='username'
                    required
                  />
                </Form.Group>
                <Form.Group className='mb-3'>
                  <Form.Label>비밀번호</Form.Label>
                  <Form.Control type='password' name='password'
                    placeholder='비밀번호 입력'
                    autoComplete='password'
                    required
                  />
                </Form.Group>
                <Button variant='primary' type='submit' className='w-100'>로그인</Button>
              </Form>
            </Card.Body>
          </Card>
        </Col>
      </Row>
    </Container>
  )
}

export default LoginForm;