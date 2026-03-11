import React from 'react';
import { Container, Row, Col, Card, Form, Button } from 'react-bootstrap';

const JoinForm = ({ join }) => {

  // 가입하기 클릭 이벤트
  const onJoin = (e) => {
    e.preventDefault();      // submit 기본 동작 방비
    const form = e.target;
    const username = form.username.value;
    const password = form.password.value;
    const name = form.name.value;
    const email = form.email.value;
    console.log(username, password, name, email);

    const data = {
      username, password, name, email
    }
    join( data );
  }

  return (
    <Container className='mt-4'>
      <Row className='justify-content-center'>
        <Col md={6}>
          <Card>
            <Card.Body>
              <Card.Title className='text-center mb-4'>회원가입</Card.Title>
              <Form onSubmit={ (e) => onJoin(e) }>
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
                {/* <Form.Group className='mb-3'>
                  <Form.Label>비밀번호 확인</Form.Label>
                  <Form.Control type='password' name='passwordConfirm'
                    placeholder='비밀번호 확인 입력'
                    onChange={handleChange}
                  />
                </Form.Group> */}
                <Form.Group className='mb-3'>
                  <Form.Label>이름</Form.Label>
                  <Form.Control type='text' name='name'
                    placeholder='이름 입력'
                    autoComplete='name'
                    required
                  />
                </Form.Group>                
                <Form.Group className='mb-3'>
                  <Form.Label>이메일</Form.Label>
                  <Form.Control type='email' name='email'
                    placeholder='이메일 입력'
                    autoComplete='email'
                    required
                  />
                </Form.Group>
                <Button variant='success' type='submit' className='w-100'>가입하기</Button>
              </Form>
            </Card.Body>
          </Card>
        </Col>
      </Row>
    </Container>
  );
}

export default JoinForm;