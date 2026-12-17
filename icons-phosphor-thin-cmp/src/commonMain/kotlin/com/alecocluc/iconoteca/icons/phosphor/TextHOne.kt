package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextHOne: ImageVector
    get() {
        if (_TextHOne != null) {
            return _TextHOne!!
        }
        _TextHOne = ImageVector.Builder(
            name = "TextHOne",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 112f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(119.47f)
                lineToRelative(-17.78f, 11.86f)
                arcToRelative(4f, 4f, 0f, true, true, -4.44f, -6.66f)
                lineToRelative(24f, -16f)
                arcTo(4f, 4f, 0f, false, true, 228f, 112f)
                close()
                moveTo(144f, 52f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                horizontalLineTo(44f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(120f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 144f, 52f)
                close()
            }
        }.build()
        return _TextHOne!!
    }

@Suppress("ObjectPropertyName")
private var _TextHOne: ImageVector? = null
