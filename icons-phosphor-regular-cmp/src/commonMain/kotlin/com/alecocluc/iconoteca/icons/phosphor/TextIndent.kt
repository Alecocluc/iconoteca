package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.TextIndent: ImageVector
    get() {
        if (_TextIndent != null) {
            return _TextIndent!!
        }
        _TextIndent = ImageVector.Builder(
            name = "TextIndent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 128f)
                close()
                moveTo(112f, 72f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(216f, 184f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(34.34f, 141.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.32f)
                lineToRelative(-40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 34.34f, 61.66f)
                lineTo(68.69f, 96f)
                lineTo(34.34f, 130.34f)
                arcTo(8f, 8f, 0f, false, false, 34.34f, 141.66f)
                close()
            }
        }.build()
        return _TextIndent!!
    }

@Suppress("ObjectPropertyName")
private var _TextIndent: ImageVector? = null
