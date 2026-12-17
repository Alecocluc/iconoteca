package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CursorClick: ImageVector
    get() {
        if (_CursorClick != null) {
            return _CursorClick!!
        }
        _CursorClick = ImageVector.Builder(
            name = "CursorClick",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120.85f, 28.42f)
                lineToRelative(8f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 14.31f, 7.16f)
                lineToRelative(-8f, 16f)
                arcToRelative(8f, 8f, 0f, true, true, -14.31f, -7.16f)
                close()
                moveTo(16f, 104f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(96f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, false, 96f, 32f)
                close()
                moveTo(28.42f, 120.85f)
                lineToRelative(-16f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 14.31f)
                lineToRelative(16f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, -7.16f, -14.31f)
                close()
                moveToRelative(135.65f, 15.9f)
                lineToRelative(50.34f, -21.88f)
                arcTo(16f, 16f, 0f, false, false, 213f, 85.07f)
                lineTo(52.92f, 32.8f)
                arcTo(15.95f, 15.95f, 0f, false, false, 32.8f, 52.92f)
                lineTo(85.07f, 213f)
                arcToRelative(15.82f, 15.82f, 0f, false, false, 14.41f, 11f)
                lineToRelative(0.78f, 0f)
                arcToRelative(15.84f, 15.84f, 0f, false, false, 14.61f, -9.59f)
                lineToRelative(21.88f, -50.34f)
                lineTo(192f, 219.31f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineToRelative(4.68f, -4.68f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -22.63f)
                close()
            }
        }.build()
        return _CursorClick!!
    }

@Suppress("ObjectPropertyName")
private var _CursorClick: ImageVector? = null
