package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ExitToApp: ImageVector
    get() {
        if (_ExitToApp != null) {
            return _ExitToApp!!
        }
        _ExitToApp = ImageVector.Builder(
            name = "ExitToApp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 600f)
                quadTo(120f, 587.25f, 128.68f, 578.62f)
                quadTo(137.35f, 570f, 150.18f, 570f)
                quadTo(163f, 570f, 171.5f, 578.62f)
                quadTo(180f, 587.25f, 180f, 600f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 360f)
                quadTo(180f, 372.75f, 171.32f, 381.37f)
                quadTo(162.65f, 390f, 149.82f, 390f)
                quadTo(137f, 390f, 128.5f, 381.37f)
                quadTo(120f, 372.75f, 120f, 360f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(486f, 510f)
                lineTo(150f, 510f)
                quadTo(137.25f, 510f, 128.63f, 501.32f)
                quadTo(120f, 492.65f, 120f, 479.82f)
                quadTo(120f, 467f, 128.63f, 458.5f)
                quadTo(137.25f, 450f, 150f, 450f)
                lineTo(486f, 450f)
                lineTo(390f, 354f)
                quadTo(381f, 345f, 381.5f, 332f)
                quadTo(382f, 319f, 390.61f, 310f)
                quadTo(400f, 301f, 413.5f, 301f)
                quadTo(427f, 301f, 436f, 310f)
                lineTo(585f, 459f)
                quadTo(590f, 464f, 592f, 469.13f)
                quadTo(594f, 474.27f, 594f, 480.13f)
                quadTo(594f, 486f, 592f, 491f)
                quadTo(590f, 496f, 585f, 501f)
                lineTo(435f, 651f)
                quadTo(425.67f, 660f, 412.83f, 659.5f)
                quadTo(400f, 659f, 390.61f, 650f)
                quadTo(382f, 641f, 382f, 627.5f)
                quadTo(382f, 614f, 391f, 605f)
                lineTo(486f, 510f)
                close()
            }
        }.build()
        return _ExitToApp!!
    }

@Suppress("ObjectPropertyName")
private var _ExitToApp: ImageVector? = null
