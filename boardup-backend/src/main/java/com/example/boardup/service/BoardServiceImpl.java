package com.example.boardup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.boardup.dto.Boards;
import com.example.boardup.mapper.BoardMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
	private final BoardMapper boardMapper;

	@Override
	public List<Boards> list() {
		return boardMapper.list();
	}

	@Override
	public Boards select(Long no) {
		return boardMapper.select(no);
	}

	@Override
	public Boards selectById(String id) {
		return boardMapper.selectById(id);
	}

	@Override
	public boolean insert(Boards entity) {
		// 게시글 등록
		int result = boardMapper.insert(entity);
		return result > 0;
	}

	@Override
	public boolean update(Boards entity) {
		// 파일 업로드용 id 조회
		Boards oldBoard = boardMapper.select(entity.getNo());
		if (oldBoard != null) {
			entity.setId(oldBoard.getId());
		}
		// 게시글 수정
		int result = boardMapper.update(entity);
		return result > 0;
	}

	@Override
	public boolean updateById(Boards entity) {
		// 게시글 수정
		int result = boardMapper.updateById(entity);
		return result > 0;
	}

	@Override
	public boolean delete(Long no) {
		Boards board = boardMapper.select(no);
		// 게시글 삭제
		int result = boardMapper.delete(no);
		return result > 0;
	}

	@Override
	public boolean deleteById(String id) {
		// 게시글 삭제
		int result = boardMapper.deleteById(id);
		return result > 0;
	}

	@Override
	public PageInfo<Boards> page(int page, int size) {
		PageHelper.startPage(page, size);
		List<Boards> list = boardMapper.list();
		PageInfo<Boards> pageInfo = new PageInfo<>(list);
		return pageInfo;
	}
}
