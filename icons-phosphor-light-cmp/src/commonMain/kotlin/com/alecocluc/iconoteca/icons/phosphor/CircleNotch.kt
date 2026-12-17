package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CircleNotch: ImageVector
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
                moveTo(230f, 128f)
                arcToRelative(102f, 102f, 0f, false, true, -204f, 0f)
                curveToRelative(0f, -40.18f, 23.35f, -76.86f, 59.5f, -93.45f)
                arcToRelative(6f, 6f, 0f, false, true, 5f, 10.9f)
                curveTo(58.61f, 60.09f, 38f, 92.49f, 38f, 128f)
                arcToRelative(90f, 90f, 0f, false, false, 180f, 0f)
                curveToRelative(0f, -35.51f, -20.61f, -67.91f, -52.5f, -82.55f)
                arcToRelative(6f, 6f, 0f, false, true, 5f, -10.9f)
                curveTo(206.65f, 51.14f, 230f, 87.82f, 230f, 128f)
                close()
            }
        }.build()
        return _CircleNotch!!
    }

@Suppress("ObjectPropertyName")
private var _CircleNotch: ImageVector? = null
