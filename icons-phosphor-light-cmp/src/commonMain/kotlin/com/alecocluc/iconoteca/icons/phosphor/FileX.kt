package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileX: ImageVector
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
                moveTo(212.24f, 83.76f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 83.76f)
                close()
                moveTo(158f, 46.48f)
                lineTo(193.52f, 82f)
                horizontalLineTo(158f)
                close()
                moveTo(202f, 216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                close()
                moveToRelative(-45.76f, -92.24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineTo(136.49f, 152f)
                lineToRelative(19.75f, 19.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(128f, 160.49f)
                lineToRelative(-19.76f, 19.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(119.51f, 152f)
                lineTo(99.76f, 132.24f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                lineTo(128f, 143.51f)
                lineToRelative(19.76f, -19.75f)
                arcTo(6f, 6f, 0f, false, true, 156.24f, 123.76f)
                close()
            }
        }.build()
        return _FileX!!
    }

@Suppress("ObjectPropertyName")
private var _FileX: ImageVector? = null
