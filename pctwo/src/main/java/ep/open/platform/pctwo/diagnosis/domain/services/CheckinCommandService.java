package ep.open.platform.pctwo.diagnosis.domain.services;

import pe.chaski.platform.pc2u20231d637.flight.domain.model.aggregates.Checkin;
import pe.chaski.platform.pc2u20231d637.flight.domain.model.commands.CreateCheckinCommand;

import java.util.Optional;

/**
 * Service interface for Checkin command operations.
 *
 * @author Tu Nombre Completo
 */
public interface CheckinCommandService {

    /**
     * Handles the creation of a new check-in.
     *
     * @param command The CreateCheckinCommand containing check-in data
     * @return Optional containing the created Checkin if successful, empty otherwise
     */
    Optional<Checkin> handle(CreateCheckinCommand command);
}