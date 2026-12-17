package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileUnlock: ImageVector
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
                moveTo(340f, 640f)
                lineTo(580f, 640f)
                lineTo(580f, 440f)
                lineTo(520f, 440f)
                lineTo(520f, 400f)
                quadTo(520f, 383f, 531.5f, 371.5f)
                quadTo(543f, 360f, 560f, 360f)
                quadTo(577f, 360f, 588.5f, 371.5f)
                quadTo(600f, 383f, 600f, 400f)
                lineTo(600f, 440f)
                lineTo(640f, 440f)
                lineTo(640f, 400f)
                quadTo(640f, 367f, 616.5f, 343.5f)
                quadTo(593f, 320f, 560f, 320f)
                quadTo(527f, 320f, 503.5f, 343.5f)
                quadTo(480f, 367f, 480f, 400f)
                lineTo(480f, 440f)
                lineTo(340f, 440f)
                lineTo(340f, 640f)
                close()
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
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
