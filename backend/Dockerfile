FROM node:20-alpine
WORKDIR /app
COPY package.json ./
RUN npm install --omit=dev
COPY . .
EXPOSE 9180
ENV PORT=9180
CMD ["npm", "start"]
