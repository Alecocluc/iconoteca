package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Wind: ImageVector
    get() {
        if (_Wind != null) {
            return _Wind!!
        }
        _Wind = ImageVector.Builder(
            name = "Wind",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 104f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8.53f)
                arcTo(8.17f, 8.17f, 0f, false, true, 24.27f, 88f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8.53f)
                arcTo(8.17f, 8.17f, 0f, false, false, 111.73f, 72f)
                horizontalLineTo(92.29f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4.58f)
                arcTo(32f, 32f, 0f, true, true, 120f, 104f)
                close()
                moveToRelative(119.92f, -2.29f)
                arcToRelative(32f, 32f, 0f, false, false, -63.59f, -2.29f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4.58f)
                horizontalLineToRelative(19.44f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 8.25f, 7.47f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8.53f)
                horizontalLineTo(32.27f)
                arcTo(8.17f, 8.17f, 0f, false, false, 24f, 127.47f)
                arcTo(8f, 8f, 0f, false, false, 32f, 136f)
                horizontalLineTo(208f)
                arcTo(32f, 32f, 0f, false, false, 239.92f, 101.71f)
                close()
                moveTo(152f, 152f)
                horizontalLineTo(40.27f)
                arcTo(8.17f, 8.17f, 0f, false, false, 32f, 159.47f)
                arcTo(8f, 8f, 0f, false, false, 40f, 168f)
                horizontalLineTo(143.73f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 8.25f, 7.47f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8.53f)
                horizontalLineTo(124.29f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4.58f)
                arcTo(32f, 32f, 0f, true, false, 152f, 152f)
                close()
            }
        }.build()
        return _Wind!!
    }

@Suppress("ObjectPropertyName")
private var _Wind: ImageVector? = null
