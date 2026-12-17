package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Plug: ImageVector
    get() {
        if (_Plug != null) {
            return _Plug!!
        }
        _Plug = ImageVector.Builder(
            name = "Plug",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(212f, 132f)
                lineToRelative(-58.63f, 58.63f)
                arcToRelative(32f, 32f, 0f, false, true, -45.25f, 0f)
                lineTo(65.37f, 147.88f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -45.25f)
                lineTo(124f, 44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.66f, 66.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(192f, 100.69f)
                lineTo(155.31f, 64f)
                lineToRelative(34.35f, -34.34f)
                arcToRelative(8f, 8f, 0f, true, false, -11.32f, -11.32f)
                lineTo(144f, 52.69f)
                lineTo(117.66f, 26.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(112.69f, 44f)
                lineToRelative(-53f, 53f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, 56.57f)
                lineToRelative(15.71f, 15.71f)
                lineTo(26.34f, 218.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(49.09f, -49.09f)
                lineToRelative(15.71f, 15.71f)
                arcToRelative(40f, 40f, 0f, false, false, 56.57f, 0f)
                lineToRelative(53f, -53f)
                lineToRelative(6.34f, 6.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(203.31f, 112f)
                lineToRelative(34.35f, -34.34f)
                arcTo(8f, 8f, 0f, false, false, 237.66f, 66.34f)
                close()
                moveTo(147.72f, 185f)
                arcToRelative(24f, 24f, 0f, false, true, -33.95f, 0f)
                lineTo(71f, 142.23f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, -33.95f)
                lineToRelative(53f, -53f)
                lineTo(200.69f, 132f)
                close()
            }
        }.build()
        return _Plug!!
    }

@Suppress("ObjectPropertyName")
private var _Plug: ImageVector? = null
