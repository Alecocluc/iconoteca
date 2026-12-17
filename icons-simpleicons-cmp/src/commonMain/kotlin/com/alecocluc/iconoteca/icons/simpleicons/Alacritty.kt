package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Alacritty: ImageVector
    get() {
        if (_Alacritty != null) {
            return _Alacritty!!
        }
        _Alacritty = ImageVector.Builder(
            name = "Alacritty",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.065f, 0f)
                lineToRelative(-8.57f, 21.269f)
                horizontalLineToRelative(3.595f)
                lineToRelative(6.91f, -16.244f)
                lineToRelative(6.91f, 16.244f)
                horizontalLineToRelative(3.594f)
                lineToRelative(-8.57f, -21.269f)
                close()
                moveToRelative(1.935f, 9.935f)
                curveToRelative(-0.76666f, 1.8547f, -1.5334f, 3.7094f, -2.298f, 5.565f)
                curveToRelative(1.475f, 4.54f, 1.475f, 4.54f, 2.298f, 8.5f)
                curveToRelative(0.823f, -3.96f, 0.823f, -3.96f, 2.297f, -8.5f)
                curveToRelative(-0.76637f, -1.8547f, -1.5315f, -3.7099f, -2.297f, -5.565f)
                close()
            }
        }.build()
        return _Alacritty!!
    }

@Suppress("ObjectPropertyName")
private var _Alacritty: ImageVector? = null
