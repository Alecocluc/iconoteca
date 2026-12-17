package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nextdotjs: ImageVector
    get() {
        if (_Nextdotjs != null) {
            return _Nextdotjs!!
        }
        _Nextdotjs = ImageVector.Builder(
            name = "Nextdotjs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.665f, 21.978f)
                curveTo(16.758f, 23.255f, 14.465f, 24f, 12f, 24f)
                curveTo(5.377f, 24f, 0f, 18.623f, 0f, 12f)
                reflectiveCurveTo(5.377f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.377f, 12f, 12f)
                curveToRelative(0f, 3.583f, -1.574f, 6.801f, -4.067f, 9.001f)
                lineTo(9.219f, 7.2f)
                horizontalLineTo(7.2f)
                verticalLineToRelative(9.596f)
                horizontalLineToRelative(1.615f)
                verticalLineTo(9.251f)
                lineToRelative(9.85f, 12.727f)
                close()
                moveToRelative(-3.332f, -8.533f)
                lineToRelative(1.6f, 2.061f)
                verticalLineTo(7.2f)
                horizontalLineToRelative(-1.6f)
                verticalLineToRelative(6.245f)
                close()
            }
        }.build()
        return _Nextdotjs!!
    }

@Suppress("ObjectPropertyName")
private var _Nextdotjs: ImageVector? = null
