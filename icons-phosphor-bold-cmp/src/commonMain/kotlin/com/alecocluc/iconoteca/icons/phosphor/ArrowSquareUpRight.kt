package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowSquareUpRight: ImageVector
    get() {
        if (_ArrowSquareUpRight != null) {
            return _ArrowSquareUpRight!!
        }
        _ArrowSquareUpRight = ImageVector.Builder(
            name = "ArrowSquareUpRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(87.51f, 168.49f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineTo(131f, 108f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(125f)
                lineToRelative(-43.51f, 43.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                close()
            }
        }.build()
        return _ArrowSquareUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareUpRight: ImageVector? = null
