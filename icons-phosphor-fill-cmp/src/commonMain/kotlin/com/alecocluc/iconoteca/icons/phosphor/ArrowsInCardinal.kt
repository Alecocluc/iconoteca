package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsInCardinal: ImageVector
    get() {
        if (_ArrowsInCardinal != null) {
            return _ArrowsInCardinal!!
        }
        _ArrowsInCardinal = ImageVector.Builder(
            name = "ArrowsInCardinal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(101.66f, 133.66f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 56f, 160f)
                verticalLineTo(136f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 101.66f, 133.66f)
                close()
                moveToRelative(20.68f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 160f, 56f)
                horizontalLineTo(136f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(56f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                close()
                moveToRelative(11.32f, 52.68f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 96f, 200f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(200f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(232f, 120f)
                horizontalLineTo(200f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 200f, 160f)
                verticalLineTo(136f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _ArrowsInCardinal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInCardinal: ImageVector? = null
