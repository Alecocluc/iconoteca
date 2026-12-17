package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowSquareUp: ImageVector
    get() {
        if (_ArrowSquareUp != null) {
            return _ArrowSquareUp!!
        }
        _ArrowSquareUp = ImageVector.Builder(
            name = "ArrowSquareUp",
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
                moveTo(87.51f, 128.49f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(140f, 117f)
                verticalLineToRelative(51f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(117f)
                lineToRelative(-11.51f, 11.52f)
                arcTo(12f, 12f, 0f, false, true, 87.51f, 128.49f)
                close()
            }
        }.build()
        return _ArrowSquareUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareUp: ImageVector? = null
