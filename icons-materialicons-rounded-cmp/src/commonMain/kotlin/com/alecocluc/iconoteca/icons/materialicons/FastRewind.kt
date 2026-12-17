package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FastRewind: ImageVector
    get() {
        if (_FastRewind != null) {
            return _FastRewind!!
        }
        _FastRewind = ImageVector.Builder(
            name = "FastRewind",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 16.07f)
                verticalLineTo(7.93f)
                curveToRelative(0f, -0.81f, -0.91f, -1.28f, -1.58f, -0.82f)
                lineToRelative(-5.77f, 4.07f)
                curveToRelative(-0.56f, 0.4f, -0.56f, 1.24f, 0f, 1.63f)
                lineToRelative(5.77f, 4.07f)
                curveToRelative(0.67f, 0.47f, 1.58f, 0f, 1.58f, -0.81f)
                close()
                moveToRelative(1.66f, -3.25f)
                lineToRelative(5.77f, 4.07f)
                curveToRelative(0.66f, 0.47f, 1.58f, -0.01f, 1.58f, -0.82f)
                verticalLineTo(7.93f)
                curveToRelative(0f, -0.81f, -0.91f, -1.28f, -1.58f, -0.82f)
                lineToRelative(-5.77f, 4.07f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.64f)
                close()
            }
        }.build()
        return _FastRewind!!
    }

@Suppress("ObjectPropertyName")
private var _FastRewind: ImageVector? = null
