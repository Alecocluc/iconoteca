package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowLineUpLeft: ImageVector
    get() {
        if (_ArrowLineUpLeft != null) {
            return _ArrowLineUpLeft!!
        }
        _ArrowLineUpLeft = ImageVector.Builder(
            name = "ArrowLineUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 216f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 216f)
                close()
                moveTo(64f, 158f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(70.49f)
                lineTo(171.76f, 172.24f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(78.49f, 62f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(96f)
                arcTo(6f, 6f, 0f, false, false, 64f, 158f)
                close()
            }
        }.build()
        return _ArrowLineUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUpLeft: ImageVector? = null
