package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PencilSlash: ImageVector
    get() {
        if (_PencilSlash != null) {
            return _PencilSlash!!
        }
        _PencilSlash = ImageVector.Builder(
            name = "PencilSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(93.05f, 98.47f)
                lineTo(38.1f, 153.42f)
                arcToRelative(13.9f, 13.9f, 0f, false, false, -4.1f, 9.89f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(92.69f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, -4.1f)
                lineTo(154.46f, 166f)
                lineToRelative(49.11f, 54f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveToRelative(67.28f, 91.84f)
                lineTo(68f, 179.52f)
                lineTo(48.48f, 160f)
                lineToRelative(52.65f, -52.64f)
                close()
                moveTo(46f, 208f)
                verticalLineTo(174.48f)
                lineTo(81.52f, 210f)
                horizontalLineTo(48f)
                arcTo(2f, 2f, 0f, false, true, 46f, 208f)
                close()
                moveToRelative(50f, -0.49f)
                lineTo(76.49f, 188f)
                lineToRelative(51.31f, -51.31f)
                lineToRelative(18.58f, 20.45f)
                close()
                moveTo(225.91f, 74.79f)
                lineTo(181.22f, 30.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineTo(119.75f, 71.77f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.49f)
                lineTo(136f, 72.48f)
                lineTo(155.52f, 92f)
                lineToRelative(-9.11f, 9.1f)
                arcToRelative(6f, 6f, 0f, true, false, 8.49f, 8.49f)
                lineToRelative(9.1f, -9.11f)
                lineTo(183.52f, 120f)
                lineToRelative(-10.44f, 10.44f)
                arcToRelative(6f, 6f, 0f, true, false, 8.49f, 8.48f)
                lineToRelative(44.34f, -44.33f)
                arcTo(14f, 14f, 0f, false, false, 225.91f, 74.79f)
                close()
                moveTo(217.42f, 86.1f)
                lineTo(192f, 111.52f)
                lineTo(168.25f, 87.76f)
                horizontalLineToRelative(0f)
                lineTo(144.49f, 64f)
                lineToRelative(25.42f, -25.41f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineToRelative(44.69f, 44.68f)
                arcTo(2f, 2f, 0f, false, true, 217.42f, 86.1f)
                close()
            }
        }.build()
        return _PencilSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSlash: ImageVector? = null
