package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Brandy: ImageVector
    get() {
        if (_Brandy != null) {
            return _Brandy!!
        }
        _Brandy = ImageVector.Builder(
            name = "Brandy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 88f)
                horizontalLineToRelative(0f)
                arcToRelative(93.64f, 93.64f, 0f, false, false, -15.21f, -51.28f)
                arcToRelative(6f, 6f, 0f, false, false, -5f, -2.72f)
                horizontalLineTo(54.23f)
                arcToRelative(6f, 6f, 0f, false, false, -5f, 2.72f)
                arcTo(93.64f, 93.64f, 0f, false, false, 34f, 88f)
                horizontalLineToRelative(0f)
                arcToRelative(94.1f, 94.1f, 0f, false, false, 88f, 93.8f)
                verticalLineTo(218f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(181.8f)
                arcTo(94.1f, 94.1f, 0f, false, false, 222f, 88f)
                close()
                moveTo(57.56f, 46f)
                horizontalLineTo(198.44f)
                arcToRelative(81.62f, 81.62f, 0f, false, true, 11.34f, 36f)
                horizontalLineTo(46.22f)
                arcTo(81.62f, 81.62f, 0f, false, true, 57.56f, 46f)
                close()
                moveTo(128f, 170f)
                arcTo(82.09f, 82.09f, 0f, false, true, 46.24f, 94f)
                horizontalLineTo(209.76f)
                arcTo(82.09f, 82.09f, 0f, false, true, 128f, 170f)
                close()
            }
        }.build()
        return _Brandy!!
    }

@Suppress("ObjectPropertyName")
private var _Brandy: ImageVector? = null
