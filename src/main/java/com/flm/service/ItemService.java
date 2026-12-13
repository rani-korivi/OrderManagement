package com.flm.service;

import java.util.List;

import com.flm.dto.AddItemRequestDTO;
import com.flm.dto.ItemRequestDTO;
import com.flm.dto.ItemResponseDTO;
import com.flm.dto.UpdateItemRequestDTO;

public interface  ItemService {
	
	public ItemResponseDTO  saveItem(AddItemRequestDTO item);

	public ItemResponseDTO getItemById(long id);
	
	public List<ItemResponseDTO> getAllItems();
	
	public ItemResponseDTO updateItem(long id , UpdateItemRequestDTO itemRequestDTO);

	public  void deleteItemById(long id);
	
	
}
