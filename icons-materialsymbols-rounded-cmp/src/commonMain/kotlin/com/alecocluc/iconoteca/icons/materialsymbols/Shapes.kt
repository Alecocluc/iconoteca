package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Shapes: ImageVector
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
                moveTo(600f, 600f)
                close()
                moveTo(380f, 880f)
                quadTo(355.25f, 880f, 337.63f, 862.37f)
                quadTo(320f, 844.75f, 320f, 820f)
                lineTo(320f, 730f)
                quadTo(320f, 717.25f, 328.68f, 708.62f)
                quadTo(337.35f, 700f, 350.18f, 700f)
                quadTo(363f, 700f, 371.5f, 708.62f)
                quadTo(380f, 717.25f, 380f, 730f)
                lineTo(380f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 380f)
                lineTo(730f, 380f)
                quadTo(717.25f, 380f, 708.63f, 371.32f)
                quadTo(700f, 362.65f, 700f, 349.82f)
                quadTo(700f, 337f, 708.63f, 328.5f)
                quadTo(717.25f, 320f, 730f, 320f)
                lineTo(820f, 320f)
                quadTo(844.75f, 320f, 862.38f, 337.62f)
                quadTo(880f, 355.25f, 880f, 380f)
                lineTo(880f, 820f)
                quadTo(880f, 844.75f, 862.38f, 862.37f)
                quadTo(844.75f, 880f, 820f, 880f)
                lineTo(380f, 880f)
                close()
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
                moveTo(515.5f, 515.71f)
                quadTo(580f, 451.42f, 580f, 360.21f)
                quadTo(580f, 269f, 515.71f, 204.5f)
                quadTo(451.42f, 140f, 360.21f, 140f)
                quadTo(269f, 140f, 204.5f, 204.29f)
                quadTo(140f, 268.58f, 140f, 359.79f)
                quadTo(140f, 451f, 204.29f, 515.5f)
                quadTo(268.58f, 580f, 359.79f, 580f)
                quadTo(451f, 580f, 515.5f, 515.71f)
                close()
                moveTo(360f, 360f)
                close()
            }
        }.build()
        return _Shapes!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes: ImageVector? = null
