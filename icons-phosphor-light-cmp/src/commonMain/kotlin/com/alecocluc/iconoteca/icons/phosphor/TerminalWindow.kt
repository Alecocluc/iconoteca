package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TerminalWindow: ImageVector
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
                moveTo(126f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -2.25f, 4.69f)
                lineToRelative(-40f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -7.5f, -9.38f)
                lineTo(110.4f, 128f)
                lineTo(76.25f, 100.69f)
                arcToRelative(6f, 6f, 0f, true, true, 7.5f, -9.38f)
                lineToRelative(40f, 32f)
                arcTo(6f, 6f, 0f, false, true, 126f, 128f)
                close()
                moveToRelative(50f, 26f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(54f, -98f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 40f, 42f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 56f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _TerminalWindow!!
    }

@Suppress("ObjectPropertyName")
private var _TerminalWindow: ImageVector? = null
