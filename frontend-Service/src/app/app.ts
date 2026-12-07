import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {

  activeSection = 'accueil';

  beneficiaries = [
    { nom: 'Alami', prenom: 'Ahmed', rib: '007123456789', type: 'PHYSIQUE' },
    { nom: 'Société Atlas', prenom: 'Direction', rib: '007987654321', type: 'MORALE' },
    { nom: 'Bennani', prenom: 'Sara', rib: '007456789123', type: 'PHYSIQUE' }
  ];

  transfers = [
    { source: '111111', destination: '222222', montant: 500, etat: 'EXECUTE' },
    { source: '333333', destination: '444444', montant: 250, etat: 'EN_ATTENTE' },
    { source: '555555', destination: '666666', montant: 800, etat: 'REJETE' }
  ];

  messages = [
    { sender: 'bot', text: 'Bonjour ! Comment puis-je vous aider ?' }
  ];

  message = '';

  showSection(section: string) {
    this.activeSection = section;
  }

  sendMessage() {
    if (this.message.trim() !== '') {
      this.messages.push({ sender: 'user', text: this.message });

      this.messages.push({
        sender: 'bot',
        text: 'Je suis un assistant de démonstration. Votre demande a bien été reçue.'
      });

      this.message = '';
    }
  }
}
