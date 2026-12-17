package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PencilSimpleSlash: ImageVector
    get() {
        if (_PencilSimpleSlash != null) {
            return _PencilSimpleSlash!!
        }
        _PencilSimpleSlash = ImageVector.Builder(
            name = "PencilSimpleSlash",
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
                moveTo(94.1f, 209.42f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, 0.58f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(163.31f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, -1.41f)
                lineToRelative(54.54f, -54.54f)
                lineToRelative(45.25f, 49.78f)
                close()
                moveTo(225.91f, 74.79f)
                lineTo(181.22f, 30.1f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineTo(119.75f, 71.77f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.49f)
                lineTo(136f, 72.48f)
                lineTo(183.52f, 120f)
                lineToRelative(-10.44f, 10.44f)
                arcToRelative(6f, 6f, 0f, true, false, 8.49f, 8.48f)
                lineToRelative(44.34f, -44.33f)
                arcTo(14f, 14f, 0f, false, false, 225.91f, 74.79f)
                close()
                moveTo(217.42f, 86.1f)
                lineTo(192f, 111.52f)
                lineTo(144.49f, 64f)
                lineToRelative(25.42f, -25.41f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineToRelative(44.69f, 44.68f)
                arcTo(2f, 2f, 0f, false, true, 217.42f, 86.1f)
                close()
            }
        }.build()
        return _PencilSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSimpleSlash: ImageVector? = null
