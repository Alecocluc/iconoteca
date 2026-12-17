package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TextHOne: ImageVector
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
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(144f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(128f)
                horizontalLineTo(72f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(56f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(56f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(111f)
                lineToRelative(-11.56f, 7.71f)
                arcToRelative(8f, 8f, 0f, true, true, -8.88f, -13.32f)
                lineToRelative(24f, -16f)
                arcTo(8f, 8f, 0f, false, true, 200f, 96f)
                close()
            }
        }.build()
        return _TextHOne!!
    }

@Suppress("ObjectPropertyName")
private var _TextHOne: ImageVector? = null
