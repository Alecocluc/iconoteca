package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Heart: ImageVector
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
                moveTo(178f, 36f)
                curveToRelative(-21.44f, 0f, -39.92f, 10.19f, -50f, 27.07f)
                curveTo(117.92f, 46.19f, 99.44f, 36f, 78f, 36f)
                arcTo(58.07f, 58.07f, 0f, false, false, 20f, 94f)
                curveToRelative(0f, 28.59f, 18f, 58.47f, 53.4f, 88.79f)
                arcToRelative(333.81f, 333.81f, 0f, false, false, 52.7f, 36.73f)
                arcToRelative(4f, 4f, 0f, false, false, 3.8f, 0f)
                arcToRelative(333.81f, 333.81f, 0f, false, false, 52.7f, -36.73f)
                curveTo(218f, 152.47f, 236f, 122.59f, 236f, 94f)
                arcTo(58.07f, 58.07f, 0f, false, false, 178f, 36f)
                close()
                moveTo(128f, 211.42f)
                curveTo(114f, 203.46f, 28f, 152.07f, 28f, 94f)
                arcTo(50.06f, 50.06f, 0f, false, true, 78f, 44f)
                curveToRelative(21.11f, 0f, 38.85f, 11.31f, 46.3f, 29.51f)
                arcToRelative(4f, 4f, 0f, false, false, 7.4f, 0f)
                curveTo(139.15f, 55.31f, 156.89f, 44f, 178f, 44f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, 50f, 50f)
                curveTo(228f, 152f, 142f, 203.46f, 128f, 211.42f)
                close()
            }
        }.build()
        return _Heart!!
    }

@Suppress("ObjectPropertyName")
private var _Heart: ImageVector? = null
