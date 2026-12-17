package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CircleNotch: ImageVector
    get() {
        if (_CircleNotch != null) {
            return _CircleNotch!!
        }
        _CircleNotch = ImageVector.Builder(
            name = "CircleNotch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 128f)
                arcToRelative(100f, 100f, 0f, false, true, -200f, 0f)
                curveToRelative(0f, -39.4f, 22.9f, -75.37f, 58.33f, -91.63f)
                arcToRelative(4f, 4f, 0f, true, true, 3.34f, 7.27f)
                curveTo(57.07f, 58.6f, 36f, 91.71f, 36f, 128f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                curveToRelative(0f, -36.29f, -21.07f, -69.4f, -53.67f, -84.36f)
                arcToRelative(4f, 4f, 0f, true, true, 3.34f, -7.27f)
                curveTo(205.1f, 52.63f, 228f, 88.6f, 228f, 128f)
                close()
            }
        }.build()
        return _CircleNotch!!
    }

@Suppress("ObjectPropertyName")
private var _CircleNotch: ImageVector? = null
