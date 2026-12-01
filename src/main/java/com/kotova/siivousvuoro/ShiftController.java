
package com.kotova.siivousvuoro;

import com.kotova.siivousvuoro.model.Shift;
import com.kotova.siivousvuoro.service.ShiftService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/shifts")
public class ShiftController {

    private final ShiftService shiftService;

    public ShiftController(ShiftService shiftService) {
        this.shiftService = shiftService;
    }

    @GetMapping
    public List<Shift> getShifts() {
        return shiftService.getAllShifts();
    }

    @PostMapping
    public Shift addShift(@RequestBody Shift shift) {
        return shiftService.addShift(shift);
    }

    @DeleteMapping("/{id}")
    public void deleteShift(@PathVariable Long id) {
    shiftService.deleteShift(id);
}

    @PutMapping("/{id}")
public Shift updateShift(
        @PathVariable Long id,
        @RequestBody Shift shift) {
    return shiftService.updateShift(id, shift);
}

@PatchMapping("/{id}/unassign")
public Shift unassignEmployee(@PathVariable Long id) {
    return shiftService.unassignEmployee(id);
}
}
