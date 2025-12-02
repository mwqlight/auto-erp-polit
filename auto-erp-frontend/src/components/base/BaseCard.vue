<template>
  <div class="base-card" :class="{ 'with-shadow': shadow, 'with-border': border }">
    <div v-if="title || $slots.header" class="card-header">
      <slot name="header">
        <div class="header-content">
          <h3 class="card-title">{{ title }}</h3>
          <div v-if="$slots.extra" class="card-extra">
            <slot name="extra" />
          </div>
        </div>
      </slot>
    </div>
    <div class="card-body">
      <slot />
    </div>
    <div v-if="$slots.footer" class="card-footer">
      <slot name="footer" />
    </div>
  </div>
</template>

<script setup lang="ts">
interface Props {
  title?: string
  shadow?: boolean
  border?: boolean
}

defineProps<Props>()
</script>

<style scoped>
.base-card {
  background: #ffffff;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.base-card.with-shadow {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.base-card.with-border {
  border: 1px solid #e4e7ed;
}

.card-header {
  padding: 16px 20px;
  border-bottom: 1px solid #f0f0f0;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-title {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.card-body {
  padding: 20px;
}

.card-footer {
  padding: 16px 20px;
  border-top: 1px solid #f0f0f0;
  background: #f8f9fa;
}

.base-card:hover {
  box-shadow: 0 4px 16px 0 rgba(0, 0, 0, 0.12);
}
</style>