package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TerminalWindow: ImageVector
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
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(-91f, 94.25f)
                lineToRelative(-40f, 32f)
                arcToRelative(8f, 8f, 0f, true, true, -10f, -12.5f)
                lineTo(107.19f, 128f)
                lineTo(75f, 102.25f)
                arcToRelative(8f, 8f, 0f, true, true, 10f, -12.5f)
                lineToRelative(40f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 12.5f)
                close()
                moveTo(176f, 168f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
        return _TerminalWindow!!
    }

@Suppress("ObjectPropertyName")
private var _TerminalWindow: ImageVector? = null
