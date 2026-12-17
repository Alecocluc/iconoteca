package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowLineUp: ImageVector
    get() {
        if (_ArrowLineUp != null) {
            return _ArrowLineUp!!
        }
        _ArrowLineUp = ImageVector.Builder(
            name = "ArrowLineUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.24f, 139.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(134f, 86.49f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(86.49f)
                lineTo(60.24f, 148.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(72f, -72f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                close()
                moveTo(216f, 34f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _ArrowLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUp: ImageVector? = null
