package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowLineDownRight: ImageVector
    get() {
        if (_ArrowLineDownRight != null) {
            return _ArrowLineDownRight!!
        }
        _ArrowLineDownRight = ImageVector.Builder(
            name = "ArrowLineDownRight",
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
                moveTo(192f, 98f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(81.52f)
                lineTo(84.24f, 83.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(177.52f, 194f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(104f)
                arcTo(6f, 6f, 0f, false, false, 192f, 98f)
                close()
            }
        }.build()
        return _ArrowLineDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDownRight: ImageVector? = null
