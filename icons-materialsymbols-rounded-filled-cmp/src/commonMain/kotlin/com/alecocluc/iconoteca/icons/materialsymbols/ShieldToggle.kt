package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShieldToggle: ImageVector
    get() {
        if (_ShieldToggle != null) {
            return _ShieldToggle!!
        }
        _ShieldToggle = ImageVector.Builder(
            name = "ShieldToggle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 440f)
                lineTo(560f, 440f)
                quadTo(593f, 440f, 616.5f, 416.5f)
                quadTo(640f, 393f, 640f, 360f)
                quadTo(640f, 327f, 616.5f, 303.5f)
                quadTo(593f, 280f, 560f, 280f)
                lineTo(400f, 280f)
                quadTo(367f, 280f, 343.5f, 303.5f)
                quadTo(320f, 327f, 320f, 360f)
                quadTo(320f, 393f, 343.5f, 416.5f)
                quadTo(367f, 440f, 400f, 440f)
                close()
                moveTo(531.5f, 388.5f)
                quadTo(520f, 377f, 520f, 360f)
                quadTo(520f, 343f, 531.5f, 331.5f)
                quadTo(543f, 320f, 560f, 320f)
                quadTo(577f, 320f, 588.5f, 331.5f)
                quadTo(600f, 343f, 600f, 360f)
                quadTo(600f, 377f, 588.5f, 388.5f)
                quadTo(577f, 400f, 560f, 400f)
                quadTo(543f, 400f, 531.5f, 388.5f)
                close()
                moveTo(400f, 640f)
                lineTo(560f, 640f)
                quadTo(593f, 640f, 616.5f, 616.5f)
                quadTo(640f, 593f, 640f, 560f)
                quadTo(640f, 527f, 616.5f, 503.5f)
                quadTo(593f, 480f, 560f, 480f)
                lineTo(400f, 480f)
                quadTo(367f, 480f, 343.5f, 503.5f)
                quadTo(320f, 527f, 320f, 560f)
                quadTo(320f, 593f, 343.5f, 616.5f)
                quadTo(367f, 640f, 400f, 640f)
                close()
                moveTo(371.5f, 588.5f)
                quadTo(360f, 577f, 360f, 560f)
                quadTo(360f, 543f, 371.5f, 531.5f)
                quadTo(383f, 520f, 400f, 520f)
                quadTo(417f, 520f, 428.5f, 531.5f)
                quadTo(440f, 543f, 440f, 560f)
                quadTo(440f, 577f, 428.5f, 588.5f)
                quadTo(417f, 600f, 400f, 600f)
                quadTo(383f, 600f, 371.5f, 588.5f)
                close()
                moveTo(470.5f, 875f)
                quadTo(466f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 222f, 171f, 206.5f)
                quadTo(182f, 191f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778f, 191f, 789f, 206.5f)
                quadTo(800f, 222f, 800f, 241f)
                lineTo(800f, 437f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494f, 874f, 489.5f, 875f)
                quadTo(485f, 876f, 480f, 876f)
                quadTo(475f, 876f, 470.5f, 875f)
                close()
            }
        }.build()
        return _ShieldToggle!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldToggle: ImageVector? = null
