package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Mystery: ImageVector
    get() {
        if (_Mystery != null) {
            return _Mystery!!
        }
        _Mystery = ImageVector.Builder(
            name = "Mystery",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 740f)
                quadTo(565f, 740f, 652.5f, 652.5f)
                quadTo(740f, 565f, 740f, 440f)
                quadTo(740f, 315f, 652.5f, 227.5f)
                quadTo(565f, 140f, 440f, 140f)
                quadTo(315f, 140f, 227.5f, 227.5f)
                quadTo(140f, 315f, 140f, 440f)
                quadTo(140f, 565f, 227.5f, 652.5f)
                quadTo(315f, 740f, 440f, 740f)
                close()
                moveTo(440f, 440f)
                close()
                moveTo(440f, 600f)
                quadTo(366f, 600f, 304.5f, 560f)
                quadTo(243f, 520f, 208f, 454f)
                quadTo(204f, 447f, 204f, 440f)
                quadTo(204f, 433f, 208f, 426f)
                quadTo(243f, 361f, 304.5f, 320.5f)
                quadTo(366f, 280f, 440f, 280f)
                quadTo(514f, 280f, 575f, 320f)
                quadTo(636f, 360f, 672f, 425f)
                quadTo(676f, 432f, 676f, 440f)
                quadTo(676f, 448f, 672f, 455f)
                quadTo(636f, 520f, 575f, 560f)
                quadTo(514f, 600f, 440f, 600f)
                close()
                moveTo(440f, 540f)
                quadTo(495f, 540f, 541f, 513.5f)
                quadTo(587f, 487f, 613f, 440f)
                quadTo(587f, 394f, 541f, 367f)
                quadTo(495f, 340f, 440f, 340f)
                quadTo(384f, 340f, 338f, 367f)
                quadTo(292f, 394f, 266f, 440f)
                quadTo(292f, 487f, 338f, 513.5f)
                quadTo(384f, 540f, 440f, 540f)
                close()
                moveTo(440f, 490f)
                quadTo(460f, 490f, 475f, 475.5f)
                quadTo(490f, 461f, 490f, 440f)
                quadTo(490f, 420f, 475f, 405f)
                quadTo(460f, 390f, 440f, 390f)
                quadTo(419f, 390f, 404.5f, 405f)
                quadTo(390f, 420f, 390f, 440f)
                quadTo(390f, 461f, 404.5f, 475.5f)
                quadTo(419f, 490f, 440f, 490f)
                close()
                moveTo(440f, 800f)
                quadTo(365f, 800f, 299.5f, 771.5f)
                quadTo(234f, 743f, 185.5f, 694.5f)
                quadTo(137f, 646f, 108.5f, 580.5f)
                quadTo(80f, 515f, 80f, 440f)
                quadTo(80f, 366f, 108.5f, 300.5f)
                quadTo(137f, 235f, 185.5f, 186f)
                quadTo(234f, 137f, 299.5f, 108.5f)
                quadTo(365f, 80f, 440f, 80f)
                quadTo(514f, 80f, 579.5f, 108.5f)
                quadTo(645f, 137f, 694f, 186f)
                quadTo(743f, 235f, 771.5f, 300.5f)
                quadTo(800f, 366f, 800f, 440f)
                quadTo(800f, 507f, 777.5f, 566f)
                quadTo(755f, 625f, 715f, 673f)
                lineTo(858f, 817f)
                quadTo(867f, 826f, 867f, 838f)
                quadTo(867f, 850f, 858f, 859f)
                quadTo(849f, 868f, 837f, 868f)
                quadTo(825f, 868f, 816f, 859f)
                lineTo(672f, 715f)
                quadTo(624f, 755f, 565f, 777.5f)
                quadTo(506f, 800f, 440f, 800f)
                close()
            }
        }.build()
        return _Mystery!!
    }

@Suppress("ObjectPropertyName")
private var _Mystery: ImageVector? = null
