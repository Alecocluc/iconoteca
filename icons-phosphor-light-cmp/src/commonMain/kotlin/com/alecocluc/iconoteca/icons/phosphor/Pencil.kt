package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pencil: ImageVector
    get() {
        if (_Pencil != null) {
            return _Pencil!!
        }
        _Pencil = ImageVector.Builder(
            name = "Pencil",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.9f, 74.78f)
                lineTo(181.21f, 30.09f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineTo(38.1f, 153.41f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -4.1f, 9.9f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(92.69f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, -4.1f)
                lineTo(225.9f, 94.58f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -19.8f)
                close()
                moveTo(48.49f, 160f)
                lineTo(136f, 72.48f)
                lineTo(155.51f, 92f)
                lineTo(68f, 179.51f)
                close()
                moveTo(46f, 208f)
                verticalLineTo(174.48f)
                lineTo(81.51f, 210f)
                horizontalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 46f, 208f)
                close()
                moveToRelative(50f, -0.49f)
                lineTo(76.49f, 188f)
                lineTo(164f, 100.48f)
                lineTo(183.51f, 120f)
                close()
                moveTo(217.41f, 86.1f)
                lineTo(192f, 111.51f)
                lineTo(144.49f, 64f)
                lineTo(169.9f, 38.58f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(44.68f, 44.69f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.83f)
                close()
            }
        }.build()
        return _Pencil!!
    }

@Suppress("ObjectPropertyName")
private var _Pencil: ImageVector? = null
