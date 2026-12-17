package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShieldToggle: ImageVector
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
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 589f, 710f, 716.5f)
                quadTo(620f, 844f, 480f, 879f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ShieldToggle!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldToggle: ImageVector? = null
