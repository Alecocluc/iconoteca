package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsHorizontal: ImageVector
    get() {
        if (_ArrowsHorizontal != null) {
            return _ArrowsHorizontal!!
        }
        _ArrowsHorizontal = ImageVector.Builder(
            name = "ArrowsHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(24f, 128f)
                lineTo(56f, 96f)
                verticalLineToRelative(64f)
                close()
                moveTo(200f, 96f)
                verticalLineToRelative(64f)
                lineToRelative(32f, -32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 122.34f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 192f, 96f)
                verticalLineToRelative(24f)
                horizontalLineTo(64f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 64f, 160f)
                verticalLineTo(136f)
                horizontalLineTo(192f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 122.34f)
                close()
                moveTo(48f, 140.69f)
                lineTo(35.31f, 128f)
                lineTo(48f, 115.31f)
                close()
                moveToRelative(160f, 0f)
                verticalLineTo(115.31f)
                lineTo(220.69f, 128f)
                close()
            }
        }.build()
        return _ArrowsHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsHorizontal: ImageVector? = null
