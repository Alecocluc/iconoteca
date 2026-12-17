package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PencilLine: ImageVector
    get() {
        if (_PencilLine != null) {
            return _PencilLine!!
        }
        _PencilLine = ImageVector.Builder(
            name = "PencilLine",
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
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(110.49f)
                lineTo(225.91f, 94.59f)
                arcTo(14f, 14f, 0f, false, false, 225.91f, 74.79f)
                close()
                moveTo(76.49f, 188f)
                lineTo(164f, 100.48f)
                lineTo(183.52f, 120f)
                lineTo(96f, 207.51f)
                close()
                moveTo(68f, 179.52f)
                lineTo(48.49f, 160f)
                lineTo(136f, 72.49f)
                lineTo(155.52f, 92f)
                close()
                moveTo(46f, 208f)
                verticalLineTo(174.48f)
                lineTo(81.52f, 210f)
                horizontalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 46f, 208f)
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
        return _PencilLine!!
    }

@Suppress("ObjectPropertyName")
private var _PencilLine: ImageVector? = null
