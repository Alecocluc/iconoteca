package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsLeftRight: ImageVector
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
                moveTo(213.66f, 181.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(188.69f, 184f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(188.69f)
                lineToRelative(-18.35f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 213.66f, 181.66f)
                close()
                moveToRelative(-139.32f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(67.31f, 88f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(67.31f)
                lineTo(85.66f, 53.66f)
                arcTo(8f, 8f, 0f, false, false, 74.34f, 42.34f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                close()
            }
        }.build()
        return _ArrowsLeftRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsLeftRight: ImageVector? = null
