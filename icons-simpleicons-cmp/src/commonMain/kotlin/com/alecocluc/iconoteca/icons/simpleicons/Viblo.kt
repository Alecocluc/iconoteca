package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Viblo: ImageVector
    get() {
        if (_Viblo != null) {
            return _Viblo!!
        }
        _Viblo = ImageVector.Builder(
            name = "Viblo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.569f, 19.68f)
                horizontalLineToRelative(2.904f)
                lineTo(21.621f, 0.018f)
                lineTo(18.705f, 0f)
                lineToRelative(-4.428f, 10.668f)
                horizontalLineTo(9.705f)
                lineTo(5.295f, 0f)
                horizontalLineTo(2.379f)
                lineToRelative(8.19f, 19.68f)
                close()
                moveToRelative(-7.02f, 1.854f)
                horizontalLineToRelative(16.908f)
                verticalLineTo(24f)
                horizontalLineTo(3.549f)
                verticalLineToRelative(-2.466f)
                close()
            }
        }.build()
        return _Viblo!!
    }

@Suppress("ObjectPropertyName")
private var _Viblo: ImageVector? = null
