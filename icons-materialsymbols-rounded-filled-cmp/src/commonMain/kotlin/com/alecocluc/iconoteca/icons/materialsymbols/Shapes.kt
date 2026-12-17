package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Shapes: ImageVector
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
                moveTo(380f, 880f)
                quadTo(355f, 880f, 337.5f, 862.5f)
                quadTo(320f, 845f, 320f, 820f)
                lineTo(320f, 725f)
                quadTo(320f, 714f, 328f, 707f)
                quadTo(336f, 700f, 347f, 701f)
                quadTo(416f, 705f, 483.5f, 677.5f)
                quadTo(551f, 650f, 600f, 601f)
                quadTo(649f, 552f, 677f, 484f)
                quadTo(705f, 416f, 701f, 347f)
                quadTo(700f, 336f, 707f, 328f)
                quadTo(714f, 320f, 725f, 320f)
                lineTo(820f, 320f)
                quadTo(845f, 320f, 862.5f, 337.5f)
                quadTo(880f, 355f, 880f, 380f)
                lineTo(880f, 820f)
                quadTo(880f, 845f, 862.5f, 862.5f)
                quadTo(845f, 880f, 820f, 880f)
                lineTo(380f, 880f)
                close()
            }
        }.build()
        return _Shapes!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes: ImageVector? = null
