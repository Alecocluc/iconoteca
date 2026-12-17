package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sparkasse: ImageVector
    get() {
        if (_Sparkasse != null) {
            return _Sparkasse!!
        }
        _Sparkasse = ImageVector.Builder(
            name = "Sparkasse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.0602f, 12.3061f)
                verticalLineToRelative(1.8455f)
                horizontalLineToRelative(14.175f)
                verticalLineToRelative(6.7773f)
                curveToRelative(0.0296f, 1.6615f, -1.4064f, 3.1066f, -3.0705f, 3.0705f)
                horizontalLineTo(5.8352f)
                curveToRelative(-1.6582f, 0.0306f, -3.1011f, -1.4121f, -3.0705f, -3.0705f)
                verticalLineToRelative(-1.225f)
                horizontalLineTo(16.908f)
                verticalLineToRelative(-1.8455f)
                horizontalLineTo(2.7648f)
                verticalLineToRelative(-6.7773f)
                curveToRelative(-0.0307f, -1.6579f, 1.4123f, -3.1012f, 3.0704f, -3.0704f)
                horizontalLineToRelative(12.3295f)
                curveToRelative(1.6641f, -0.0363f, 3.1f, 1.4095f, 3.0705f, 3.0705f)
                verticalLineToRelative(1.225f)
                horizontalLineTo(7.0602f)
                close()
                moveToRelative(4.9241f, -6.1486f)
                curveToRelative(1.7003f, 0f, 3.0787f, -1.3784f, 3.0787f, -3.0787f)
                reflectiveCurveTo(13.6847f, 0f, 11.9843f, 0f)
                reflectiveCurveTo(8.9055f, 1.3784f, 8.9055f, 3.0788f)
                reflectiveCurveToRelative(1.3785f, 3.0787f, 3.0788f, 3.0787f)
                close()
            }
        }.build()
        return _Sparkasse!!
    }

@Suppress("ObjectPropertyName")
private var _Sparkasse: ImageVector? = null
