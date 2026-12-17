package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Shapes: ImageVector
    get() {
        if (_Shapes != null) {
            return _Shapes!!
        }
        _Shapes = ImageVector.Builder(
            name = "Shapes",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(161.5f, 558.5f)
                quadTo(80f, 477f, 80f, 360f)
                quadTo(80f, 243f, 161.5f, 161.5f)
                quadTo(243f, 80f, 360f, 80f)
                quadTo(477f, 80f, 558.5f, 161.5f)
                quadTo(640f, 243f, 640f, 360f)
                quadTo(640f, 477f, 558.5f, 558.5f)
                quadTo(477f, 640f, 360f, 640f)
                quadTo(243f, 640f, 161.5f, 558.5f)
                close()
                moveTo(320f, 820f)
                lineTo(320f, 698f)
                quadTo(330f, 700f, 340f, 700f)
                lineTo(360f, 700f)
                quadTo(501.67f, 700f, 600.83f, 600.83f)
                quadTo(700f, 501.67f, 700f, 360f)
                lineTo(700f, 340f)
                quadTo(700f, 330f, 698f, 320f)
                lineTo(820f, 320f)
                quadTo(844.75f, 320f, 862.38f, 337.62f)
                quadTo(880f, 355.25f, 880f, 380f)
                lineTo(880f, 820f)
                quadTo(880f, 844.75f, 862.38f, 862.37f)
                quadTo(844.75f, 880f, 820f, 880f)
                lineTo(380f, 880f)
                quadTo(355.25f, 880f, 337.63f, 862.37f)
                quadTo(320f, 844.75f, 320f, 820f)
                close()
            }
        }.build()
        return _Shapes!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes: ImageVector? = null
