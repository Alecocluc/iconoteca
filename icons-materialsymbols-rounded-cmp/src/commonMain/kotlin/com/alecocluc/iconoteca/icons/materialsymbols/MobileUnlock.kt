package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileUnlock: ImageVector
    get() {
        if (_MobileUnlock != null) {
            return _MobileUnlock!!
        }
        _MobileUnlock = ImageVector.Builder(
            name = "MobileUnlock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 640f)
                lineTo(540f, 640f)
                quadTo(557f, 640f, 568.5f, 628.5f)
                quadTo(580f, 617f, 580f, 600f)
                lineTo(580f, 480f)
                quadTo(580f, 463f, 568.5f, 451.5f)
                quadTo(557f, 440f, 540f, 440f)
                lineTo(520f, 440f)
                lineTo(520f, 400f)
                quadTo(520f, 383f, 531.5f, 371.5f)
                quadTo(543f, 360f, 560f, 360f)
                quadTo(577f, 360f, 588.5f, 371.5f)
                quadTo(600f, 383f, 600f, 400f)
                lineTo(600f, 420f)
                quadTo(600f, 428f, 606f, 434f)
                quadTo(612f, 440f, 620f, 440f)
                quadTo(628f, 440f, 634f, 434f)
                quadTo(640f, 428f, 640f, 420f)
                lineTo(640f, 400f)
                quadTo(640f, 367f, 616.5f, 343.5f)
                quadTo(593f, 320f, 560f, 320f)
                quadTo(527f, 320f, 503.5f, 343.5f)
                quadTo(480f, 367f, 480f, 400f)
                lineTo(480f, 440f)
                lineTo(380f, 440f)
                quadTo(363f, 440f, 351.5f, 451.5f)
                quadTo(340f, 463f, 340f, 480f)
                lineTo(340f, 600f)
                quadTo(340f, 617f, 351.5f, 628.5f)
                quadTo(363f, 640f, 380f, 640f)
                close()
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _MobileUnlock!!
    }

@Suppress("ObjectPropertyName")
private var _MobileUnlock: ImageVector? = null
