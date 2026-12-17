package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Automattic: ImageVector
    get() {
        if (_Automattic != null) {
            return _Automattic!!
        }
        _Automattic = ImageVector.Builder(
            name = "Automattic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.521f, 8.11f)
                arcToRelative(1.497f, 1.497f, 0f, false, true, 0.433f, 2.102f)
                lineToRelative(-3.511f, 5.441f)
                arcToRelative(1.496f, 1.496f, 0f, false, true, -2.068f, 0.457f)
                arcToRelative(1.507f, 1.507f, 0f, false, true, -0.44f, -2.08f)
                lineToRelative(3.513f, -5.44f)
                curveToRelative(0.215f, -0.335f, 0.554f, -0.57f, 0.943f, -0.655f)
                curveToRelative(0.39f, -0.085f, 0.796f, -0.04f, 1.13f, 0.175f)
                close()
                moveTo(11.98f, 23.03f)
                curveTo(4.713f, 23.03f, 0f, 17.79f, 0f, 12.338f)
                verticalLineToRelative(-0.676f)
                curveTo(0f, 6.117f, 4.713f, 0.97f, 11.98f, 0.97f)
                curveTo(19.246f, 0.97f, 24f, 6.117f, 24f, 11.662f)
                verticalLineToRelative(0.676f)
                curveToRelative(0f, 5.453f, -4.713f, 10.692f, -12.02f, 10.692f)
                close()
                moveToRelative(8.133f, -11.31f)
                curveToRelative(0f, -3.974f, -2.888f, -7.51f, -8.133f, -7.51f)
                curveToRelative(-5.245f, 0f, -8.087f, 3.542f, -8.087f, 7.51f)
                verticalLineToRelative(0.497f)
                curveToRelative(0f, 3.974f, 2.888f, 7.578f, 8.087f, 7.578f)
                curveToRelative(5.198f, 0f, 8.133f, -3.604f, 8.133f, -7.578f)
                verticalLineToRelative(-0.497f)
                close()
            }
        }.build()
        return _Automattic!!
    }

@Suppress("ObjectPropertyName")
private var _Automattic: ImageVector? = null
