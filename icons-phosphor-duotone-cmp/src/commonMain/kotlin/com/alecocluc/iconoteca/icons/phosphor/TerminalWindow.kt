package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TerminalWindow: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -3f, 6.25f)
                lineToRelative(-40f, 32f)
                arcToRelative(8f, 8f, 0f, true, true, -10f, -12.5f)
                lineTo(107.19f, 128f)
                lineTo(75f, 102.25f)
                arcToRelative(8f, 8f, 0f, true, true, 10f, -12.5f)
                lineToRelative(40f, 32f)
                arcTo(8f, 8f, 0f, false, true, 128f, 128f)
                close()
                moveToRelative(48f, 24f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(56f, -96f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveTo(216f, 200f)
                verticalLineTo(56f)
                horizontalLineTo(40f)
                verticalLineTo(200f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _TerminalWindow!!
    }

@Suppress("ObjectPropertyName")
private var _TerminalWindow: ImageVector? = null
