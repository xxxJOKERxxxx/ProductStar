package com.productstar.step1.block3.practice02.task1;

public interface BookingOperations {
    void bookWorkspace(User user, Workspace workspace)
            throws UserNotRegisteredException, WorkspaceNotAvailableException;

    void cancelBooking(User user, Workspace workspace) throws UserNotRegisteredException;
}
