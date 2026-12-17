package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TerminalWindow: ImageVector
    get() {
        if (_TerminalWindow != null) {
            return _TerminalWindow!!
        }
        _TerminalWindow = ImageVector.Builder(
            name = "TerminalWindow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122.5f, 124.88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 6.24f)
                lineToRelative(-40f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5f, -6.24f)
                lineTo(113.6f, 128f)
                lineTo(77.5f, 99.12f)
                arcToRelative(4f, 4f, 0f, false, true, 5f, -6.24f)
                close()
                moveTo(176f, 156f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(228f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 40f, 44f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 56f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _TerminalWindow!!
    }

@Suppress("ObjectPropertyName")
private var _TerminalWindow: ImageVector? = null
