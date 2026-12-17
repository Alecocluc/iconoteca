package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowCircleDownLeft: ImageVector
    get() {
        if (_ArrowCircleDownLeft != null) {
            return _ArrowCircleDownLeft!!
        }
        _ArrowCircleDownLeft = ImageVector.Builder(
            name = "ArrowCircleDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveTo(168.49f, 87.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineTo(125f, 148f)
                horizontalLineToRelative(19f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(19f)
                lineToRelative(43.51f, -43.52f)
                arcTo(12f, 12f, 0f, false, true, 168.49f, 87.51f)
                close()
            }
        }.build()
        return _ArrowCircleDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownLeft: ImageVector? = null
