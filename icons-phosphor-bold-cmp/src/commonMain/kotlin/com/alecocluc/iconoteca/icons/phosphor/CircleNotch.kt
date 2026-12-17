package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CircleNotch: ImageVector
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
                moveTo(236f, 128f)
                arcToRelative(108f, 108f, 0f, false, true, -216f, 0f)
                curveToRelative(0f, -42.52f, 24.73f, -81.34f, 63f, -98.9f)
                arcTo(12f, 12f, 0f, true, true, 93f, 50.91f)
                curveTo(63.24f, 64.57f, 44f, 94.83f, 44f, 128f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                curveToRelative(0f, -33.17f, -19.24f, -63.43f, -49f, -77.09f)
                arcTo(12f, 12f, 0f, true, true, 173f, 29.1f)
                curveTo(211.27f, 46.66f, 236f, 85.48f, 236f, 128f)
                close()
            }
        }.build()
        return _CircleNotch!!
    }

@Suppress("ObjectPropertyName")
private var _CircleNotch: ImageVector? = null
