package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileX: ImageVector
    get() {
        if (_FileX != null) {
            return _FileX!!
        }
        _FileX = ImageVector.Builder(
            name = "FileX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.83f, 85.17f)
                lineToRelative(-56f, -56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 85.17f)
                close()
                moveTo(156f, 41.65f)
                lineTo(198.34f, 84f)
                horizontalLineTo(156f)
                close()
                moveTo(200f, 220f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                verticalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 200f, 220f)
                close()
                moveToRelative(-45.17f, -89.17f)
                lineTo(133.66f, 152f)
                lineToRelative(21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(128f, 157.66f)
                lineToRelative(-21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(122.34f, 152f)
                lineToRelative(-21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, -5.66f)
                lineTo(128f, 146.34f)
                lineToRelative(21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _FileX!!
    }

@Suppress("ObjectPropertyName")
private var _FileX: ImageVector? = null
