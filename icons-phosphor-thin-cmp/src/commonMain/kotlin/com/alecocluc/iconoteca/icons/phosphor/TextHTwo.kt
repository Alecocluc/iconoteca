package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextHTwo: ImageVector
    get() {
        if (_TextHTwo != null) {
            return _TextHTwo!!
        }
        _TextHTwo = ImageVector.Builder(
            name = "TextHTwo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 56f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(120f)
                horizontalLineTo(44f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(56f)
                horizontalLineToRelative(96f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(92f, 148f)
                horizontalLineTo(200f)
                lineToRelative(38.36f, -51.15f)
                arcToRelative(28f, 28f, 0f, true, false, -48.77f, -26.18f)
                arcToRelative(4f, 4f, 0f, true, false, 7.54f, 2.66f)
                arcTo(20.36f, 20.36f, 0f, false, true, 200f, 124f)
                arcTo(20f, 20f, 0f, false, true, 232f, 148f)
                lineTo(188.8f, 205.6f)
                arcTo(4f, 4f, 0f, false, false, 192f, 212f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _TextHTwo!!
    }

@Suppress("ObjectPropertyName")
private var _TextHTwo: ImageVector? = null
