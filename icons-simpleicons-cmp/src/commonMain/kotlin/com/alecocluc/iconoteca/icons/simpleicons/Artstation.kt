package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Artstation: ImageVector
    get() {
        if (_Artstation != null) {
            return _Artstation!!
        }
        _Artstation = ImageVector.Builder(
            name = "Artstation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 17.723f)
                lineToRelative(2.027f, 3.505f)
                horizontalLineToRelative(0.001f)
                arcToRelative(2.424f, 2.424f, 0f, false, false, 2.164f, 1.333f)
                horizontalLineToRelative(13.457f)
                lineToRelative(-2.792f, -4.838f)
                horizontalLineTo(0f)
                close()
                moveToRelative(24f, 0.025f)
                curveToRelative(0f, -0.484f, -0.143f, -0.935f, -0.388f, -1.314f)
                lineTo(15.728f, 2.728f)
                arcToRelative(2.424f, 2.424f, 0f, false, false, -2.142f, -1.289f)
                horizontalLineTo(9.419f)
                lineTo(21.598f, 22.54f)
                lineToRelative(1.92f, -3.325f)
                curveToRelative(0.378f, -0.637f, 0.482f, -0.919f, 0.482f, -1.467f)
                close()
                moveToRelative(-11.129f, -3.462f)
                lineTo(7.428f, 4.858f)
                lineToRelative(-5.444f, 9.428f)
                horizontalLineToRelative(10.887f)
                close()
            }
        }.build()
        return _Artstation!!
    }

@Suppress("ObjectPropertyName")
private var _Artstation: ImageVector? = null
