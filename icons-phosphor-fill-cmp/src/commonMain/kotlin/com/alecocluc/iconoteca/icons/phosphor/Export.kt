package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Export: ImageVector
    get() {
        if (_Export != null) {
            return _Export!!
        }
        _Export = ImageVector.Builder(
            name = "Export",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 96f)
                horizontalLineTo(120f)
                verticalLineTo(43.31f)
                lineTo(93.66f, 69.66f)
                arcTo(8f, 8f, 0f, false, true, 82.34f, 58.34f)
                lineToRelative(40f, -40f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(40f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(136f, 43.31f)
                close()
                moveToRelative(64f, 0f)
                horizontalLineTo(136f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(112f)
                arcTo(16f, 16f, 0f, false, false, 200f, 96f)
                close()
            }
        }.build()
        return _Export!!
    }

@Suppress("ObjectPropertyName")
private var _Export: ImageVector? = null
