package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextT: ImageVector
    get() {
        if (_TextT != null) {
            return _TextT!!
        }
        _TextT = ImageVector.Builder(
            name = "TextT",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 56f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(132f)
                verticalLineTo(196f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(28f)
                verticalLineTo(60f)
                horizontalLineTo(60f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 204f, 56f)
                close()
            }
        }.build()
        return _TextT!!
    }

@Suppress("ObjectPropertyName")
private var _TextT: ImageVector? = null
