package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Doordash: ImageVector
    get() {
        if (_Doordash != null) {
            return _Doordash!!
        }
        _Doordash = ImageVector.Builder(
            name = "Doordash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.071f, 8.409f)
                arcToRelative(6.09f, 6.09f, 0f, false, false, -5.396f, -3.228f)
                horizontalLineTo(0.584f)
                arcTo(0.589f, 0.589f, 0f, false, false, 0.17f, 6.184f)
                lineTo(3.894f, 9.93f)
                arcToRelative(1.752f, 1.752f, 0f, false, false, 1.242f, 0.516f)
                horizontalLineToRelative(12.049f)
                arcToRelative(1.554f, 1.554f, 0f, true, true, 0.031f, 3.108f)
                horizontalLineTo(8.91f)
                arcToRelative(0.589f, 0.589f, 0f, false, false, -0.415f, 1.003f)
                lineToRelative(3.725f, 3.747f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.242f, 0.516f)
                horizontalLineToRelative(3.757f)
                curveToRelative(4.887f, 0f, 8.584f, -5.225f, 5.852f, -10.413f)
            }
        }.build()
        return _Doordash!!
    }

@Suppress("ObjectPropertyName")
private var _Doordash: ImageVector? = null
