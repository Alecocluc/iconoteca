package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextHOne: ImageVector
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
                moveTo(236f, 112f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(134.42f)
                lineTo(206.66f, 138f)
                arcToRelative(12f, 12f, 0f, false, true, -13.32f, -20f)
                lineToRelative(24f, -16f)
                arcTo(12f, 12f, 0f, false, true, 236f, 112f)
                close()
                moveTo(144f, 44f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                horizontalLineTo(52f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(128f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 144f, 44f)
                close()
            }
        }.build()
        return _TextHOne!!
    }

@Suppress("ObjectPropertyName")
private var _TextHOne: ImageVector? = null
