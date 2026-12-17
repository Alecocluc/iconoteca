package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Calendar: ImageVector
    get() {
        if (_Calendar != null) {
            return _Calendar!!
        }
        _Calendar = ImageVector.Builder(
            name = "Calendar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(184f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(88f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(112f, 184f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(132.94f)
                lineToRelative(-4.42f, 2.22f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, -14.32f)
                lineToRelative(16f, -8f)
                arcTo(8f, 8f, 0f, false, true, 112f, 120f)
                close()
                moveToRelative(56f, -8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, -6.4f, -12.8f)
                lineToRelative(28.78f, -38.37f)
                arcTo(8f, 8f, 0f, true, false, 145.07f, 132f)
                arcToRelative(8f, 8f, 0f, true, true, -13.85f, -8f)
                arcTo(24f, 24f, 0f, false, true, 176f, 136f)
                arcToRelative(23.76f, 23.76f, 0f, false, true, -4.84f, 14.45f)
                lineTo(152f, 176f)
                close()
                moveTo(48f, 80f)
                verticalLineTo(48f)
                horizontalLineTo(72f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48f)
                horizontalLineToRelative(24f)
                verticalLineTo(80f)
                close()
            }
        }.build()
        return _Calendar!!
    }

@Suppress("ObjectPropertyName")
private var _Calendar: ImageVector? = null
