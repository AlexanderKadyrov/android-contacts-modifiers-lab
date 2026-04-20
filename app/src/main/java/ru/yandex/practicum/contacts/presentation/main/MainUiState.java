package ru.yandex.practicum.contacts.presentation.main;

import java.util.Collections;
import java.util.Set;

import ru.yandex.practicum.contacts.model.ContactType;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

class MainUiState {

    static class Actions {

        Action<Boolean> finishActivity = new Action<>(false);
        Action<String> showSortTypeDialog = new Action<>(null);
        Action<Set<ContactType>> showFilterContactTypeDialog = new Action<>(Collections.emptySet());

        @NonNull
        Actions copy() {
            final Actions copy = new Actions();
            copy.finishActivity = new Action<>(finishActivity.data);
            copy.showSortTypeDialog = new Action<>(showSortTypeDialog.data);
            copy.showFilterContactTypeDialog = new Action<>(showFilterContactTypeDialog.data);
            return copy;
        }

        void clear() {
            finishActivity.data = false;
            showSortTypeDialog.data = null;
            showFilterContactTypeDialog.data = Collections.emptySet();
        }
    }

    static class Action<T> {

        @Nullable
        T data;

        Action(@Nullable T value) {
            this.data = value;
        }
    }

    static class MenuBadges {

        @Nullable
        MenuBadge sort = null;
        @Nullable
        MenuBadge filter = null;
        @Nullable
        MenuBadge search = null;

        MenuBadges copy() {
            final MenuBadges copy = new MenuBadges();
            copy.sort = sort == null ? null : new MenuBadge(sort.value);
            copy.filter = filter == null ? null : new MenuBadge(filter.value);
            copy.search = search == null ? null : new MenuBadge(search.value);
            return copy;
        }
    }

    static class MenuBadge {

        int value;

        MenuBadge(int value) {
            this.value = value;
        }
    }

    private boolean searchVisibility = false;
    private boolean resetSearchButtonVisibility = false;

    private Actions actions = new Actions();
    private MenuBadges menuBadges = new MenuBadges();

    @NonNull
    MainUiState copy() {
        final MainUiState copy = new MainUiState();
        copy.searchVisibility = searchVisibility;
        copy.resetSearchButtonVisibility = resetSearchButtonVisibility;
        copy.actions = actions.copy();
        copy.menuBadges = menuBadges.copy();
        return copy;
    }

    boolean searchVisibility() {
        return searchVisibility;
    }

    void setSearchVisibility(boolean searchVisibility) {
        this.searchVisibility = searchVisibility;
    }

    boolean resetSearchButtonVisibility() {
        return resetSearchButtonVisibility;
    }

    void setResetSearchButtonVisibility(boolean resetSearchButtonVisibility) {
        this.resetSearchButtonVisibility = resetSearchButtonVisibility;
    }

    Actions actions() {
        return actions;
    }

    MenuBadges menuBadges() {
        return menuBadges;
    }
}
