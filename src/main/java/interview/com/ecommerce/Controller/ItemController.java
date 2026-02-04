package interview.com.ecommerce.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import interview.com.ecommerce.model.Item;
import interview.com.ecommerce.model.Store;

@RestController
@RequestMapping("/itemStore")
public class ItemController 
{
	@Autowired
    private Store store;
	
	//to add item
	
	@PostMapping
	 public String addItem(@RequestBody Item item)
	  {
		  if(item.getName()!=null && item.getDescription()!=null)
		  {
		  store.addItem(item);
		  }
		  return "item add sucessfully";
	  }
	
	//get single item
	@GetMapping("/singleItem")
	public Item getItemById(@RequestParam int id)
	{
		return store.getItemById(id);
	}
	
	@GetMapping("/allItems")
	public List<Item> getAllItems()
	{
		return store.getAllItems();
	}
	
	
}
