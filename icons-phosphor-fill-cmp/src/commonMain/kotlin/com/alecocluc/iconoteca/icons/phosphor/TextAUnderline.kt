package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TextAUnderline: ImageVector
    get() {
        if (_TextAUnderline != null) {
            return _TextAUnderline!!
        }
        _TextAUnderline = ImageVector.Builder(
            name = "TextAUnderline",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148.73f, 120f)
                horizontalLineTo(107.27f)
                lineTo(128f, 75.09f)
                close()
                moveTo(216f, 32f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 32f)
                close()
                moveTo(76.65f, 167.26f)
                arcToRelative(8f, 8f, 0f, false, false, 10.61f, -3.91f)
                lineTo(99.89f, 136f)
                horizontalLineToRelative(56.22f)
                lineToRelative(12.63f, 27.35f)
                arcToRelative(8f, 8f, 0f, false, false, 14.52f, -6.7f)
                lineToRelative(-48f, -104f)
                arcToRelative(8f, 8f, 0f, false, false, -14.52f, 0f)
                lineToRelative(-48f, 104f)
                arcTo(8f, 8f, 0f, false, false, 76.65f, 167.26f)
                close()
                moveTo(200f, 192f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(192f)
                arcTo(8f, 8f, 0f, false, false, 200f, 192f)
                close()
            }
        }.build()
        return _TextAUnderline!!
    }

@Suppress("ObjectPropertyName")
private var _TextAUnderline: ImageVector? = null
