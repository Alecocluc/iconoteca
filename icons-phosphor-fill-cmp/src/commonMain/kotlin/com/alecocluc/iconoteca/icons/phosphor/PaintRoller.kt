package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PaintRoller: ImageVector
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
                moveTo(248f, 104f)
                verticalLineToRelative(50f)
                arcToRelative(16.07f, 16.07f, 0f, false, true, -11.6f, 15.38f)
                lineTo(136f, 198f)
                verticalLineToRelative(34f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(198f)
                arcToRelative(16.07f, 16.07f, 0f, false, true, 11.6f, -15.38f)
                lineTo(232f, 154f)
                verticalLineTo(104f)
                horizontalLineTo(216f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(104f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(32f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 48f, 48f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(88f)
                horizontalLineToRelative(16f)
                arcTo(16f, 16f, 0f, false, true, 248f, 104f)
                close()
            }
        }.build()
        return _PaintRoller!!
    }

@Suppress("ObjectPropertyName")
private var _PaintRoller: ImageVector? = null
