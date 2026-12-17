package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowUpLeft: ImageVector
    get() {
        if (_ArrowUpLeft != null) {
            return _ArrowUpLeft!!
        }
        _ArrowUpLeft = ImageVector.Builder(
            name = "ArrowUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200.49f, 200.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(76f, 93f)
                verticalLineToRelative(75f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 64f, 52f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(93f)
                lineTo(200.49f, 183.51f)
                arcTo(12f, 12f, 0f, false, true, 200.49f, 200.49f)
                close()
            }
        }.build()
        return _ArrowUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpLeft: ImageVector? = null
