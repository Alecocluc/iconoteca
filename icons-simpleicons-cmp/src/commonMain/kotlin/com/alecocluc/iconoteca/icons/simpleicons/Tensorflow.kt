package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tensorflow: ImageVector
    get() {
        if (_Tensorflow != null) {
            return _Tensorflow!!
        }
        _Tensorflow = ImageVector.Builder(
            name = "Tensorflow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.292f, 5.856f)
                lineTo(11.54f, 0f)
                verticalLineToRelative(24f)
                lineToRelative(-4.095f, -2.378f)
                verticalLineTo(7.603f)
                lineToRelative(-6.168f, 3.564f)
                lineToRelative(0.015f, -5.31f)
                close()
                moveToRelative(21.43f, 5.311f)
                lineToRelative(-0.014f, -5.31f)
                lineTo(12.46f, 0f)
                verticalLineToRelative(24f)
                lineToRelative(4.095f, -2.378f)
                verticalLineTo(14.87f)
                lineToRelative(3.092f, 1.788f)
                lineToRelative(-0.018f, -4.618f)
                lineToRelative(-3.074f, -1.756f)
                verticalLineTo(7.603f)
                lineToRelative(6.168f, 3.564f)
                close()
            }
        }.build()
        return _Tensorflow!!
    }

@Suppress("ObjectPropertyName")
private var _Tensorflow: ImageVector? = null
