package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TerminalWindow: ImageVector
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
                moveTo(72.5f, 150.63f)
                lineTo(100.79f, 128f)
                lineTo(72.5f, 105.37f)
                arcToRelative(12f, 12f, 0f, true, true, 15f, -18.74f)
                lineToRelative(40f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 18.74f)
                lineToRelative(-40f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -15f, -18.74f)
                close()
                moveTo(144f, 172f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(236f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 40f, 36f)
                horizontalLineTo(216f)
                arcTo(20f, 20f, 0f, false, true, 236f, 56f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(44f)
                verticalLineTo(196f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _TerminalWindow!!
    }

@Suppress("ObjectPropertyName")
private var _TerminalWindow: ImageVector? = null
