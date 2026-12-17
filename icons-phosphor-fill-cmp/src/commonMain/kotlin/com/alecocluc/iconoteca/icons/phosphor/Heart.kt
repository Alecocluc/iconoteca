package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Heart: ImageVector
    get() {
        if (_Heart != null) {
            return _Heart!!
        }
        _Heart = ImageVector.Builder(
            name = "Heart",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 94f)
                curveToRelative(0f, 70f, -103.79f, 126.66f, -108.21f, 129f)
                arcToRelative(8f, 8f, 0f, false, true, -7.58f, 0f)
                curveTo(119.79f, 220.66f, 16f, 164f, 16f, 94f)
                arcTo(62.07f, 62.07f, 0f, false, true, 78f, 32f)
                curveToRelative(20.65f, 0f, 38.73f, 8.88f, 50f, 23.89f)
                curveTo(139.27f, 40.88f, 157.35f, 32f, 178f, 32f)
                arcTo(62.07f, 62.07f, 0f, false, true, 240f, 94f)
                close()
            }
        }.build()
        return _Heart!!
    }

@Suppress("ObjectPropertyName")
private var _Heart: ImageVector? = null
