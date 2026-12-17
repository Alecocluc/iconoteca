package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Decapcms: ImageVector
    get() {
        if (_Decapcms != null) {
            return _Decapcms!!
        }
        _Decapcms = ImageVector.Builder(
            name = "Decapcms",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.947f, 13.177f)
                curveToRelative(0f, 3.263f, -2f, 5.649f, -4.736f, 5.649f)
                horizontalLineToRelative(-2.773f)
                verticalLineToRelative(-5.65f)
                horizontalLineTo(6.282f)
                verticalLineToRelative(10.387f)
                horizontalLineToRelative(7.93f)
                curveToRelative(5.403f, 0f, 9.788f, -4.668f, 9.788f, -10.386f)
                horizontalLineToRelative(-5.052f)
                close()
                moveTo(7.894f, 0.476f)
                lineTo(0f, 1.212f)
                lineToRelative(0.948f, 10.352f)
                lineToRelative(5.157f, -0.456f)
                lineToRelative(-0.526f, -5.615f)
                lineToRelative(2.737f, -0.245f)
                curveToRelative(2.737f, -0.246f, 4.91f, 1.93f, 5.227f, 5.193f)
                lineToRelative(5.052f, -0.458f)
                curveToRelative(-0.49f, -5.752f, -5.297f, -9.998f, -10.7f, -9.507f)
                close()
            }
        }.build()
        return _Decapcms!!
    }

@Suppress("ObjectPropertyName")
private var _Decapcms: ImageVector? = null
