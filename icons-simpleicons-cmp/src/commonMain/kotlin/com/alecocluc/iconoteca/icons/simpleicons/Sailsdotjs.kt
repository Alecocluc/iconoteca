package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sailsdotjs: ImageVector
    get() {
        if (_Sailsdotjs != null) {
            return _Sailsdotjs!!
        }
        _Sailsdotjs = ImageVector.Builder(
            name = "Sailsdotjs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.23828f, 24f)
                reflectiveCurveTo(-6.9375f, 9.39844f, 11.9375f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(2.23828f)
                moveTo(14.85938f, 24f)
                verticalLineTo(9.125f)
                reflectiveCurveToRelative(3.01171f, 4.91406f, 9.1328f, 14.875f)
                horizontalLineToRelative(-9.1328f)
            }
        }.build()
        return _Sailsdotjs!!
    }

@Suppress("ObjectPropertyName")
private var _Sailsdotjs: ImageVector? = null
