package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsDownUp: ImageVector
    get() {
        if (_ArrowsDownUp != null) {
            return _ArrowsDownUp!!
        }
        _ArrowsDownUp = ImageVector.Builder(
            name = "ArrowsDownUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(119.39f, 172.94f)
                arcToRelative(8f, 8f, 0f, false, true, -1.73f, 8.72f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, true, 48f, 168f)
                horizontalLineTo(72f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(168f)
                horizontalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, true, 119.39f, 172.94f)
                close()
                moveToRelative(94.27f, -98.6f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 144f, 88f)
                horizontalLineToRelative(24f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
            }
        }.build()
        return _ArrowsDownUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsDownUp: ImageVector? = null
