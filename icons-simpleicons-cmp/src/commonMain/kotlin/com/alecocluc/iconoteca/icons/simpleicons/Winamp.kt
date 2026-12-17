package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Winamp: ImageVector
    get() {
        if (_Winamp != null) {
            return _Winamp!!
        }
        _Winamp = ImageVector.Builder(
            name = "Winamp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.902f, 0f)
                arcToRelative(0.987f, 0.987f, 0f, false, false, -0.91f, 0.604f)
                lineToRelative(-6.139f, 14.57f)
                curveToRelative(-0.176f, 0.42f, 0.131f, 0.883f, 0.586f, 0.883f)
                horizontalLineTo(8.66f)
                arcToRelative(0.987f, 0.987f, 0f, false, false, 0.91f, -0.604f)
                lineTo(15.707f, 0.883f)
                arcTo(0.636f, 0.636f, 0f, false, false, 15.12f, 0f)
                horizontalLineToRelative(-3.219f)
                close()
                moveToRelative(3.438f, 7.943f)
                arcToRelative(0.987f, 0.987f, 0f, false, false, -0.91f, 0.604f)
                lineToRelative(-6.137f, 14.57f)
                curveToRelative(-0.177f, 0.42f, 0.13f, 0.883f, 0.586f, 0.883f)
                horizontalLineToRelative(3.219f)
                arcToRelative(0.987f, 0.987f, 0f, false, false, 0.91f, -0.604f)
                lineToRelative(6.138f, -14.57f)
                arcToRelative(0.636f, 0.636f, 0f, false, false, -0.586f, -0.883f)
                horizontalLineToRelative(-3.22f)
                close()
            }
        }.build()
        return _Winamp!!
    }

@Suppress("ObjectPropertyName")
private var _Winamp: ImageVector? = null
