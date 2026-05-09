import { Directive, ElementRef, HostListener, Input } from '@angular/core';

@Directive({ selector: 'img[appImgFallback]' })
export class ImgFallbackDirective {
  @Input('appImgFallback') categoryOrName = '';
  private failed = false;

  constructor(private element: ElementRef<HTMLImageElement>) {}

  @HostListener('error') onError(): void {
    if (this.failed) return;
    this.failed = true;
    const img = this.element.nativeElement;
    img.src = this.resolveFallback(this.categoryOrName || img.alt || 'product');
    img.classList.add('fallback-product-image');
  }

  private resolveFallback(value: string): string {
    const text = value.toLowerCase();
    if (/(phone|iphone|pixel|galaxy|redmi|smartphone|samsung|xiaomi)/.test(text)) return 'assets/products/smartphones.svg';
    if (/(macbook|laptop|dell|thinkpad|asus|computer)/.test(text)) return 'assets/products/laptops.svg';
    if (/(headphone|airpods|speaker|microphone|sony|jbl|audio)/.test(text)) return 'assets/products/audio.svg';
    if (/(playstation|xbox|keyboard|mouse|gaming|razer|logitech)/.test(text)) return 'assets/products/gaming.svg';
    if (/(backpack|watch|wallet|sneaker|fashion|leather)/.test(text)) return 'assets/products/fashion.svg';
    if (/(chair|stand|lamp|charger|charging|home|desk|office)/.test(text)) return 'assets/products/home-office.svg';
    if (/(beauty|toothbrush|dyson|oneblade|skincare|groomer|dryer)/.test(text)) return 'assets/products/beauty.svg';
    if (/(book|code|design|habits|system)/.test(text)) return 'assets/products/books.svg';
    return 'assets/products/default-product.svg';
  }
}
