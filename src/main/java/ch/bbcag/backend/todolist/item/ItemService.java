package ch.bbcag.backend.todolist.item;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository, PasswordEncoder passwordEncoder) {
        this.itemRepository = itemRepository;
    }

    public Item create(Item item) {
        return itemRepository.save(item);
    }

    public Item findById(Integer id) {
        return itemRepository.findById(id).orElseThrow(EntityNotFoundException::new);
    }

    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    public Item update(Item changingItem, Integer id) {
        Item existingItem = this.findById(id);
        mergeItems(existingItem, changingItem);
        return itemRepository.save(existingItem);
    }

    public Item insert(Item newItem) {
        return itemRepository.save(newItem);
    }

    public void deleteById(Integer id) {
        itemRepository.deleteById(id);
    }

    private void mergeItems(Item existingItem, Item changingItem) {
        if (changingItem.getName() != null) {
            existingItem.setName(changingItem.getName());
        }
        if (changingItem.getDescription() != null) {
            existingItem.setDescription(changingItem.getDescription());
        }
        if (changingItem.getDoneAt() != null) {
            existingItem.setDoneAt(changingItem.getDoneAt());
        }
        if (changingItem.getDeletedAt() != null) {
            existingItem.setDeletedAt(changingItem.getDeletedAt());
        }
        if (changingItem.getPerson() != null) {
            existingItem.setPerson(changingItem.getPerson());
        }
    }
}
