package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Airbrake: ImageVector
    get() {
        if (_Airbrake != null) {
            return _Airbrake!!
        }
        _Airbrake = ImageVector.Builder(
            name = "Airbrake",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.815f, 0.576f)
                lineTo(24f, 23.424f)
                horizontalLineToRelative(-6.072f)
                lineTo(10.679f, 0.576f)
                close()
                moveToRelative(-6.456f, 0f)
                lineToRelative(1.872f, 5.929f)
                lineToRelative(-2.447f, 7.751f)
                curveToRelative(1.038f, 0.183f, 2.09f, 0.28f, 3.144f, 0.288f)
                curveToRelative(0.576f, 0f, 1.175f, -0.048f, 1.824f, -0.096f)
                lineToRelative(1.151f, 3.912f)
                arcToRelative(28.7f, 28.7f, 0f, false, true, -2.951f, 0.169f)
                arcToRelative(26.568f, 26.568f, 0f, false, true, -4.32f, -0.361f)
                lineTo(5.88f, 23.424f)
                horizontalLineTo(0f)
                lineTo(8.181f, 0.576f)
                close()
            }
        }.build()
        return _Airbrake!!
    }

@Suppress("ObjectPropertyName")
private var _Airbrake: ImageVector? = null
