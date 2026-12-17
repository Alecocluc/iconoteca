package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.StarOfDavid: ImageVector
    get() {
        if (_StarOfDavid != null) {
            return _StarOfDavid!!
        }
        _StarOfDavid = ImageVector.Builder(
            name = "StarOfDavid",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196.61f, 128f)
                lineToRelative(30.86f, -54f)
                arcTo(4f, 4f, 0f, false, false, 224f, 68f)
                horizontalLineTo(162.33f)
                lineTo(131.47f, 14f)
                arcToRelative(4f, 4f, 0f, false, false, -6.94f, 0f)
                lineTo(93.66f, 68f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -3.47f, 6f)
                lineToRelative(30.85f, 54f)
                lineTo(28.53f, 182f)
                arcTo(4f, 4f, 0f, false, false, 32f, 188f)
                horizontalLineTo(93.66f)
                lineToRelative(30.87f, 54f)
                arcToRelative(4f, 4f, 0f, false, false, 6.94f, 0f)
                lineToRelative(30.86f, -54f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 3.47f, -6f)
                close()
                moveToRelative(20.5f, -52f)
                lineTo(192f, 119.94f)
                lineTo(166.9f, 76f)
                close()
                moveToRelative(-29.72f, 52f)
                lineToRelative(-29.7f, 52f)
                lineTo(98.3f, 180f)
                lineTo(68.59f, 128f)
                lineTo(98.3f, 76f)
                lineToRelative(59.39f, 0f)
                close()
                moveTo(128f, 24.06f)
                lineToRelative(25.12f, 44f)
                horizontalLineTo(102.87f)
                close()
                moveTo(38.89f, 76f)
                horizontalLineTo(89.08f)
                lineTo(64f, 119.94f)
                close()
                moveToRelative(0f, 103.92f)
                lineTo(64f, 136.06f)
                lineTo(89.08f, 180f)
                close()
                moveToRelative(89.11f, 52f)
                lineToRelative(-25.13f, -44f)
                horizontalLineToRelative(50.25f)
                close()
                moveTo(166.9f, 180f)
                lineTo(192f, 136.06f)
                lineTo(217.11f, 180f)
                close()
            }
        }.build()
        return _StarOfDavid!!
    }

@Suppress("ObjectPropertyName")
private var _StarOfDavid: ImageVector? = null
