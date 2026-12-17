package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Flyover: ImageVector
    get() {
        if (_Flyover != null) {
            return _Flyover!!
        }
        _Flyover = ImageVector.Builder(
            name = "Flyover",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 435f)
                lineTo(80f, 373f)
                quadTo(178f, 347f, 278f, 336.5f)
                quadTo(378f, 326f, 480f, 326f)
                quadTo(582f, 326f, 682f, 336.5f)
                quadTo(782f, 347f, 880f, 373f)
                lineTo(880f, 435f)
                quadTo(860f, 430f, 840f, 425.5f)
                quadTo(820f, 421f, 800f, 417f)
                lineTo(800f, 551f)
                lineTo(740f, 551f)
                lineTo(740f, 406f)
                quadTo(675f, 395f, 610.5f, 390.5f)
                quadTo(546f, 386f, 480f, 386f)
                quadTo(414f, 386f, 349.5f, 390f)
                quadTo(285f, 394f, 220f, 405f)
                lineTo(220f, 551f)
                lineTo(160f, 551f)
                lineTo(160f, 416f)
                quadTo(140f, 420f, 120f, 425f)
                lineTo(80f, 435f)
                close()
                moveTo(253f, 840f)
                lineTo(309f, 491f)
                quadTo(323f, 489f, 339f, 488f)
                quadTo(355f, 487f, 369f, 486f)
                lineTo(312f, 840f)
                lineTo(253f, 840f)
                close()
                moveTo(369f, 120f)
                lineTo(428f, 120f)
                lineTo(411f, 224f)
                quadTo(397f, 225f, 381f, 226.5f)
                quadTo(365f, 228f, 351f, 229f)
                lineTo(369f, 120f)
                close()
                moveTo(450f, 840f)
                lineTo(510f, 840f)
                lineTo(510f, 699f)
                lineTo(450f, 699f)
                lineTo(450f, 840f)
                close()
                moveTo(450f, 593f)
                lineTo(510f, 593f)
                lineTo(510f, 486f)
                lineTo(450f, 486f)
                lineTo(450f, 593f)
                close()
                moveTo(531f, 120f)
                lineTo(591f, 120f)
                lineTo(609f, 229f)
                quadTo(595f, 228f, 578.5f, 226.5f)
                quadTo(562f, 225f, 548f, 224f)
                lineTo(531f, 120f)
                close()
                moveTo(647f, 840f)
                lineTo(590f, 486f)
                quadTo(604f, 487f, 620.5f, 488.5f)
                quadTo(637f, 490f, 651f, 492f)
                lineTo(707f, 840f)
                lineTo(647f, 840f)
                close()
            }
        }.build()
        return _Flyover!!
    }

@Suppress("ObjectPropertyName")
private var _Flyover: ImageVector? = null
