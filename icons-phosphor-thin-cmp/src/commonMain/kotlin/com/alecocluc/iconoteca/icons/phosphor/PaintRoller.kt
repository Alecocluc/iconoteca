package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaintRoller: ImageVector
    get() {
        if (_PaintRoller != null) {
            return _PaintRoller!!
        }
        _PaintRoller = ImageVector.Builder(
            name = "PaintRoller",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 92f)
                horizontalLineTo(212f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 64f)
                verticalLineTo(92f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(36f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(100f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(50f)
                arcToRelative(4f, 4f, 0f, false, true, -2.9f, 3.84f)
                lineTo(132.7f, 186.5f)
                arcTo(12f, 12f, 0f, false, false, 124f, 198f)
                verticalLineToRelative(34f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(198f)
                arcToRelative(4f, 4f, 0f, false, true, 2.9f, -3.84f)
                lineTo(235.3f, 165.5f)
                arcTo(12f, 12f, 0f, false, false, 244f, 154f)
                verticalLineTo(104f)
                arcTo(12f, 12f, 0f, false, false, 232f, 92f)
                close()
                moveToRelative(-28f, 36f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _PaintRoller!!
    }

@Suppress("ObjectPropertyName")
private var _PaintRoller: ImageVector? = null
