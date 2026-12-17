package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Path: ImageVector
    get() {
        if (_Path != null) {
            return _Path!!
        }
        _Path = ImageVector.Builder(
            name = "Path",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 170f)
                arcToRelative(30.05f, 30.05f, 0f, false, false, -29.4f, 24f)
                horizontalLineTo(72f)
                arcToRelative(34f, 34f, 0f, false, true, 0f, -68f)
                horizontalLineToRelative(96f)
                arcToRelative(38f, 38f, 0f, false, false, 0f, -76f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, 52f)
                horizontalLineTo(72f)
                arcToRelative(46f, 46f, 0f, false, false, 0f, 92f)
                horizontalLineToRelative(98.6f)
                arcTo(30f, 30f, 0f, true, false, 200f, 170f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 200f, 218f)
                close()
            }
        }.build()
        return _Path!!
    }

@Suppress("ObjectPropertyName")
private var _Path: ImageVector? = null
