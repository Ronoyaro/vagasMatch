import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "VagasMatch | Evolua sua apresentação profissional",
  description:
    "Entenda o alinhamento entre seu perfil profissional e a vaga que você deseja alcançar.",
};

export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
  return (
    <html lang="pt-BR">
      <body>{children}</body>
    </html>
  );
}
