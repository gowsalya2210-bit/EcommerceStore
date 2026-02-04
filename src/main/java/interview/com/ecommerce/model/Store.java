package interview.com.ecommerce.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class Store 
{
  private List<Item> items = new ArrayList<Item>();
  
  //Add the item
  public void addItem(Item item)
  {
	  items.add(item);
  }
  
  //get an item by id
  public Item getItemById(int id)
  {
	  for(Item i: items)
	  {
		  if(i.getId()==id)
		  {
			  return i;
		  }
		 
	  }
		  return null;
  }
  
  //fetch all items
  public List<Item> getAllItems()
  {
	  return items;
  }
}
