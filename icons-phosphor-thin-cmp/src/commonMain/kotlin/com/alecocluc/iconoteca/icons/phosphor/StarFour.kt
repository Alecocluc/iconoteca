package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.StarFour: ImageVector
    get() {
        if (_StarFour != null) {
            return _StarFour!!
        }
        _StarFour = ImageVector.Builder(
            name = "StarFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.13f, 116.77f)
                lineTo(164.67f, 93.69f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -2.36f, -2.36f)
                lineTo(139.23f, 27.87f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, -22.46f, 0f)
                lineTo(93.69f, 91.33f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, -2.36f, 2.36f)
                lineTo(27.87f, 116.77f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 0f, 22.46f)
                lineToRelative(63.46f, 23.08f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 2.36f, 2.36f)
                lineToRelative(23.08f, 63.46f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 22.46f, 0f)
                lineToRelative(23.08f, -63.46f)
                horizontalLineToRelative(0f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 2.36f, -2.36f)
                lineToRelative(63.46f, -23.08f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 0f, -22.46f)
                close()
                moveToRelative(-2.73f, 15f)
                lineToRelative(-63.46f, 23.07f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, -7.15f, 7.15f)
                lineTo(131.72f, 225.4f)
                arcToRelative(4f, 4f, 0f, false, true, -7.44f, 0f)
                lineToRelative(-23.07f, -63.46f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, -7.15f, -7.15f)
                lineTo(30.6f, 131.72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -7.44f)
                lineToRelative(63.46f, -23.07f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 7.15f, -7.15f)
                lineTo(124.28f, 30.6f)
                arcToRelative(4f, 4f, 0f, false, true, 7.44f, 0f)
                lineToRelative(23.07f, 63.46f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 7.15f, 7.15f)
                lineToRelative(63.46f, 23.07f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 7.44f)
                close()
            }
        }.build()
        return _StarFour!!
    }

@Suppress("ObjectPropertyName")
private var _StarFour: ImageVector? = null
