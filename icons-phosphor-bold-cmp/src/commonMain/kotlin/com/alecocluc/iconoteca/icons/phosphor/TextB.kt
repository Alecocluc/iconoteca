package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextB: ImageVector
    get() {
        if (_TextB != null) {
            return _TextB!!
        }
        _TextB = ImageVector.Builder(
            name = "TextB",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(177.08f, 114.46f)
                arcTo(48f, 48f, 0f, false, false, 140f, 36f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 48f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(52f, 52f, 0f, false, false, 25.08f, -97.54f)
                close()
                moveTo(84f, 60f)
                horizontalLineToRelative(56f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                horizontalLineTo(84f)
                close()
                moveToRelative(68f, 128f)
                horizontalLineTo(84f)
                verticalLineTo(132f)
                horizontalLineToRelative(68f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 56f)
                close()
            }
        }.build()
        return _TextB!!
    }

@Suppress("ObjectPropertyName")
private var _TextB: ImageVector? = null
