package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowCircleUpLeft: ImageVector
    get() {
        if (_ArrowCircleUpLeft != null) {
            return _ArrowCircleUpLeft!!
        }
        _ArrowCircleUpLeft = ImageVector.Builder(
            name = "ArrowCircleUpLeft",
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
                moveToRelative(40.49f, -60.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(108f, 125f)
                verticalLineToRelative(19f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, true, 96f, 84f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(125f)
                close()
            }
        }.build()
        return _ArrowCircleUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleUpLeft: ImageVector? = null
