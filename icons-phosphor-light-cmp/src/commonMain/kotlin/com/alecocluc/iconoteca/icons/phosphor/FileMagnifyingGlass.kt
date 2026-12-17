package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileMagnifyingGlass: ImageVector
    get() {
        if (_FileMagnifyingGlass != null) {
            return _FileMagnifyingGlass!!
        }
        _FileMagnifyingGlass = ImageVector.Builder(
            name = "FileMagnifyingGlass",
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
                moveTo(200f, 218f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineTo(216f)
                arcTo(2f, 2f, 0f, false, true, 200f, 218f)
                close()
                moveToRelative(-48.11f, -50.59f)
                arcToRelative(34.05f, 34.05f, 0f, true, false, -8.48f, 8.48f)
                lineToRelative(12.35f, 12.35f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(102f, 148f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, 22f)
                arcTo(22f, 22f, 0f, false, true, 102f, 148f)
                close()
            }
        }.build()
        return _FileMagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _FileMagnifyingGlass: ImageVector? = null
