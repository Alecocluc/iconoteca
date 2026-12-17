package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Pen: ImageVector
    get() {
        if (_Pen != null) {
            return _Pen!!
        }
        _Pen = ImageVector.Builder(
            name = "Pen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.91f, 74.79f)
                lineTo(181.22f, 30.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineTo(38.1f, 153.41f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -4.1f, 9.9f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(92.69f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, -4.1f)
                lineToRelative(86.16f, -86.16f)
                lineToRelative(4.61f, 18.42f)
                lineToRelative(-37.6f, 37.6f)
                arcToRelative(6f, 6f, 0f, true, false, 8.49f, 8.48f)
                lineToRelative(40f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, 1.58f, -5.7f)
                lineToRelative(-7.18f, -28.7f)
                lineToRelative(27.26f, -27.25f)
                arcTo(14f, 14f, 0f, false, false, 225.91f, 74.79f)
                close()
                moveTo(46f, 208f)
                verticalLineTo(174.49f)
                lineTo(81.52f, 210f)
                horizontalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 46f, 208f)
                close()
                moveToRelative(50f, -0.49f)
                lineTo(48.48f, 160f)
                lineTo(136f, 72.49f)
                lineTo(183.52f, 120f)
                close()
                moveTo(217.42f, 86.1f)
                lineTo(192f, 111.52f)
                lineTo(144.49f, 64f)
                lineTo(169.9f, 38.59f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(44.69f, 44.68f)
                arcTo(2f, 2f, 0f, false, true, 217.42f, 86.1f)
                close()
            }
        }.build()
        return _Pen!!
    }

@Suppress("ObjectPropertyName")
private var _Pen: ImageVector? = null
