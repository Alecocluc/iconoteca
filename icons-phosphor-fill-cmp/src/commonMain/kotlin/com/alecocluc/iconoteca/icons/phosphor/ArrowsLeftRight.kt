package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsLeftRight: ImageVector
    get() {
        if (_ArrowsLeftRight != null) {
            return _ArrowsLeftRight!!
        }
        _ArrowsLeftRight = ImageVector.Builder(
            name = "ArrowsLeftRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42.34f, 85.66f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, true, 88f, 48f)
                verticalLineTo(72f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(88f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                close()
                moveToRelative(171.32f, 84.68f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 168f, 144f)
                verticalLineToRelative(24f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(168f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 170.34f)
                close()
            }
        }.build()
        return _ArrowsLeftRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsLeftRight: ImageVector? = null
