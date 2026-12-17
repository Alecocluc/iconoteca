package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowLineDownLeft: ImageVector
    get() {
        if (_ArrowLineDownLeft != null) {
            return _ArrowLineDownLeft!!
        }
        _ArrowLineDownLeft = ImageVector.Builder(
            name = "ArrowLineDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 40f)
                close()
                moveTo(171.76f, 83.76f)
                lineTo(70f, 185.52f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(78.48f)
                lineTo(180.24f, 92.24f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                close()
            }
        }.build()
        return _ArrowLineDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDownLeft: ImageVector? = null
