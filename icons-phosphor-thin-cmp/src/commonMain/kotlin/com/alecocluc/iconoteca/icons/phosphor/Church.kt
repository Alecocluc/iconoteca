package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Church: ImageVector
    get() {
        if (_Church != null) {
            return _Church!!
        }
        _Church = ImageVector.Builder(
            name = "Church",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.06f, 148.57f)
                lineTo(188f, 125.74f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -2f, -3.47f)
                lineTo(132f, 69.68f)
                verticalLineTo(44f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(36f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(20f)
                verticalLineTo(69.68f)
                lineTo(70f, 100.53f)
                arcTo(4f, 4f, 0f, false, false, 68f, 104f)
                verticalLineToRelative(21.74f)
                lineTo(29.94f, 148.57f)
                arcTo(4f, 4f, 0f, false, false, 28f, 152f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(152f)
                arcTo(4f, 4f, 0f, false, false, 226.06f, 148.57f)
                close()
                moveTo(36f, 154.26f)
                lineToRelative(32f, -19.2f)
                verticalLineTo(212f)
                horizontalLineTo(36f)
                close()
                moveTo(128f, 148f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(44f)
                horizontalLineTo(76f)
                verticalLineTo(106.32f)
                lineToRelative(52f, -29.71f)
                lineToRelative(52f, 29.71f)
                verticalLineTo(212f)
                horizontalLineTo(148f)
                verticalLineTo(168f)
                arcTo(20f, 20f, 0f, false, false, 128f, 148f)
                close()
                moveToRelative(92f, 64f)
                horizontalLineTo(188f)
                verticalLineTo(135.06f)
                lineToRelative(32f, 19.2f)
                close()
            }
        }.build()
        return _Church!!
    }

@Suppress("ObjectPropertyName")
private var _Church: ImageVector? = null
