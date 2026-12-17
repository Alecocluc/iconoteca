package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wellfound: ImageVector
    get() {
        if (_Wellfound != null) {
            return _Wellfound!!
        }
        _Wellfound = ImageVector.Builder(
            name = "Wellfound",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.998f, 8.128f)
                curveToRelative(0.063f, -1.379f, -1.612f, -2.376f, -2.795f, -1.664f)
                curveToRelative(-1.23f, 0.598f, -1.322f, 2.52f, -0.156f, 3.234f)
                curveToRelative(1.2f, 0.862f, 2.995f, -0.09f, 2.951f, -1.57f)
                close()
                moveToRelative(0f, 7.748f)
                curveToRelative(0.063f, -1.38f, -1.612f, -2.377f, -2.795f, -1.665f)
                curveToRelative(-1.23f, 0.598f, -1.322f, 2.52f, -0.156f, 3.234f)
                curveToRelative(1.2f, 0.863f, 2.995f, -0.09f, 2.951f, -1.57f)
                close()
                moveToRelative(-20.5f, 1.762f)
                lineTo(0f, 6.364f)
                horizontalLineToRelative(3.257f)
                lineToRelative(2.066f, 8.106f)
                lineToRelative(2.245f, -8.106f)
                horizontalLineToRelative(3.267f)
                lineToRelative(2.244f, 8.106f)
                lineToRelative(2.065f, -8.106f)
                horizontalLineToRelative(3.257f)
                lineToRelative(-3.54f, 11.274f)
                horizontalLineTo(11.39f)
                curveToRelative(-0.73f, -2.713f, -1.46f, -5.426f, -2.188f, -8.14f)
                lineToRelative(-2.233f, 8.14f)
                horizontalLineTo(3.5f)
                close()
            }
        }.build()
        return _Wellfound!!
    }

@Suppress("ObjectPropertyName")
private var _Wellfound: ImageVector? = null
