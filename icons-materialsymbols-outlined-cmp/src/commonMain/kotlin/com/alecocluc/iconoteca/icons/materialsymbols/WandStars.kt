package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WandStars: ImageVector
    get() {
        if (_WandStars != null) {
            return _WandStars!!
        }
        _WandStars = ImageVector.Builder(
            name = "WandStars",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162f, 839f)
                lineTo(120f, 797f)
                lineTo(446f, 471f)
                lineTo(261f, 425f)
                lineTo(453f, 305f)
                lineTo(437f, 80f)
                lineTo(610f, 225f)
                lineTo(819f, 141f)
                lineTo(734f, 350f)
                lineTo(880f, 523f)
                lineTo(654f, 506f)
                lineTo(535f, 698f)
                lineTo(489f, 513f)
                lineTo(162f, 839f)
                close()
                moveTo(187f, 295f)
                lineTo(120f, 228f)
                lineTo(188f, 160f)
                lineTo(255f, 227f)
                lineTo(187f, 295f)
                close()
                moveTo(559f, 546f)
                lineTo(622f, 444f)
                lineTo(742f, 453f)
                lineTo(664f, 361f)
                lineTo(709f, 250f)
                lineTo(598f, 295f)
                lineTo(506f, 217f)
                lineTo(515f, 337f)
                lineTo(413f, 401f)
                lineTo(530f, 430f)
                lineTo(559f, 546f)
                close()
                moveTo(733f, 840f)
                lineTo(666f, 772f)
                lineTo(733f, 705f)
                lineTo(800f, 773f)
                lineTo(733f, 840f)
                close()
                moveTo(578f, 381f)
                close()
            }
        }.build()
        return _WandStars!!
    }

@Suppress("ObjectPropertyName")
private var _WandStars: ImageVector? = null
