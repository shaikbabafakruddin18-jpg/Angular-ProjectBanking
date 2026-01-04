import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UserService, User } from '../services/user.service';

@Component({
    selector: 'app-users',
    standalone: true,
    imports: [CommonModule, FormsModule],
    templateUrl: './users.component.html',
    styleUrl: './users.component.scss'
})
export class UsersComponent implements OnInit {
    users: User[] = [];
    newUser: User = { username: '', fullName: '', role: 'USER', password: '' };
    showForm = false;

    constructor(private userService: UserService) { }

    ngOnInit(): void {
        this.loadUsers();
    }

    loadUsers() {
        this.userService.getAllUsers().subscribe(data => this.users = data);
    }

    onSubmit() {
        this.userService.createUser(this.newUser).subscribe(() => {
            this.loadUsers();
            this.showForm = false;
            this.newUser = { username: '', fullName: '', role: 'USER', password: '' };
        });
    }

    deleteUser(id: number | undefined) {
        if (id) {
            if (confirm('Are you sure you want to delete this user?')) {
                this.userService.deleteUser(id).subscribe(() => this.loadUsers());
            }
        }
    }
}
