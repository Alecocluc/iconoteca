package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Spinner: ImageVector
    get() {
        if (_Spinner != null) {
            return _Spinner!!
        }
        _Spinner = ImageVector.Builder(
            name = "Spinner",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 32f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(41.25f, 54.75f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -1.18f)
                lineTo(198.71f, 63f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineTo(170.43f, 79.92f)
                arcToRelative(4f, 4f, 0f, false, false, 2.82f, 6.83f)
                close()
                moveTo(224f, 124f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-47.92f, 46.43f)
                arcToRelative(4f, 4f, 0f, true, false, -5.65f, 5.65f)
                lineToRelative(22.62f, 22.63f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                close()
                moveTo(128f, 188f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(192f)
                arcTo(4f, 4f, 0f, false, false, 128f, 188f)
                close()
                moveTo(79.92f, 170.43f)
                lineTo(57.29f, 193.05f)
                arcTo(4f, 4f, 0f, false, false, 63f, 198.71f)
                lineToRelative(22.62f, -22.63f)
                arcToRelative(4f, 4f, 0f, true, false, -5.65f, -5.65f)
                close()
                moveTo(68f, 128f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 68f, 128f)
                close()
                moveTo(63f, 57.29f)
                arcTo(4f, 4f, 0f, false, false, 57.29f, 63f)
                lineTo(79.92f, 85.57f)
                arcToRelative(4f, 4f, 0f, true, false, 5.65f, -5.65f)
                close()
            }
        }.build()
        return _Spinner!!
    }

@Suppress("ObjectPropertyName")
private var _Spinner: ImageVector? = null
