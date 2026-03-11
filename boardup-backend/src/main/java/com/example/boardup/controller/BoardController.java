package com.example.boardup.controller;

import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.boardup.dto.Boards;
import com.example.boardup.dto.Pagination;
import com.example.boardup.service.BoardService;
import com.github.pagehelper.PageInfo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/boards")
public class BoardController {
	private final BoardService boardService;

	// ✨sp-crud
	// /boards?page=1&size=10
	@GetMapping()
	public ResponseEntity<?> getAll(
			@RequestParam(value = "page", required = false, defaultValue = "1") int page,
			@RequestParam(value = "size", required = false, defaultValue = "10") int size, 
			Pagination pagination) {
		try {
			PageInfo<Boards> pageInfo = boardService.page(page, size);
			pagination.setPage(page);
			pagination.setSize(size);
			pagination.setTotal(pageInfo.getTotal());
			Map<String, Object> response = new HashMap<>();
			response.put("list", pageInfo.getList());
			response.put("pagination", pagination);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getOne(
			@PathVariable("id") String id) {
		try {
			// 게시글
			Boards board = boardService.selectById(id);
			Map<String, Object> response = new HashMap<>();
			response.put("board", board);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping(value = "")
	public ResponseEntity<?> create(Boards board) {
		try {
			boolean result = boardService.insert(board);
			if (result)
				return new ResponseEntity<>(board, HttpStatus.CREATED);
			else
				return new ResponseEntity<>("FAIL", HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping(value = "")
	public ResponseEntity<?> update(Boards board) {
		try {
			boolean result = boardService.updateById(board);
			if (result)
				return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
			else
				return new ResponseEntity<>("FAIL", HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> destroy(@PathVariable("id") String id) {
		try {
			boolean result = boardService.deleteById(id);
			if (result)
				return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
			else
				return new ResponseEntity<>("FAIL", HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
