package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.OrangeSlice: ImageVector
    get() {
        if (_OrangeSlice != null) {
            return _OrangeSlice!!
        }
        _OrangeSlice = ImageVector.Builder(
            name = "OrangeSlice",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 84f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(124f, 124f, 0f, false, false, 248f, 0f)
                arcTo(4f, 4f, 0f, false, false, 248f, 84f)
                close()
                moveTo(71.53f, 150.13f)
                lineTo(124f, 97.66f)
                verticalLineTo(171.9f)
                arcTo(83.67f, 83.67f, 0f, false, true, 71.53f, 150.13f)
                close()
                moveToRelative(-5.66f, -5.66f)
                arcTo(83.67f, 83.67f, 0f, false, true, 44.1f, 92f)
                horizontalLineToRelative(74.24f)
                close()
                moveTo(132f, 97.66f)
                lineToRelative(52.47f, 52.47f)
                arcTo(83.67f, 83.67f, 0f, false, true, 132f, 171.9f)
                close()
                moveToRelative(58.13f, 46.81f)
                lineTo(137.66f, 92f)
                horizontalLineTo(211.9f)
                arcTo(83.67f, 83.67f, 0f, false, true, 190.13f, 144.47f)
                close()
                moveTo(128f, 204f)
                arcTo(116.14f, 116.14f, 0f, false, true, 12.07f, 92f)
                horizontalLineToRelative(24f)
                arcToRelative(92f, 92f, 0f, false, false, 183.82f, 0f)
                horizontalLineToRelative(24f)
                arcTo(116.14f, 116.14f, 0f, false, true, 128f, 204f)
                close()
            }
        }.build()
        return _OrangeSlice!!
    }

@Suppress("ObjectPropertyName")
private var _OrangeSlice: ImageVector? = null
