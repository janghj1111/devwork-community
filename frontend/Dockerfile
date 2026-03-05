FROM node:20-alpine
WORKDIR /app
COPY package.json ./
RUN npm ci
COPY . .
EXPOSE 5180
ENV VITE_API_URL=http://localhost:9180
RUN npm run build
CMD ["npm", "run", "preview", "--", "--host", "0.0.0.0"]
