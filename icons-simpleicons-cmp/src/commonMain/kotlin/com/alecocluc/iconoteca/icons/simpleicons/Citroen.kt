package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Citroen: ImageVector
    get() {
        if (_Citroen != null) {
            return _Citroen!!
        }
        _Citroen = ImageVector.Builder(
            name = "Citroen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(6.684f, 0f, 2.292f, 5.38f, 2.292f, 12f)
                reflectiveCurveTo(6.652f, 24f, 12f, 24f)
                curveToRelative(5.347f, 0f, 9.708f, -5.38f, 9.708f, -12f)
                reflectiveCurveTo(17.316f, 0f, 12f, 0f)
                close()
                moveTo(4.106f, 16.233f)
                curveToRelative(-0.19f, -0.604f, -0.35f, -1.241f, -0.414f, -1.878f)
                lineTo(12f, 8.18f)
                lineToRelative(8.371f, 6.175f)
                arcToRelative(12.334f, 12.334f, 0f, false, true, -0.413f, 1.878f)
                verticalLineToRelative(0.032f)
                horizontalLineToRelative(-0.032f)
                lineTo(12f, 10.345f)
                close()
                moveToRelative(0.923f, 2.101f)
                lineToRelative(-0.032f, -0.032f)
                lineTo(12f, 13.114f)
                lineToRelative(7.003f, 5.188f)
                verticalLineToRelative(0.032f)
                curveToRelative(-1.655f, 2.897f, -4.202f, 4.616f, -6.987f, 4.616f)
                reflectiveCurveToRelative(-5.363f, -1.751f, -6.987f, -4.616f)
                close()
                moveTo(12f, 5.347f)
                lineToRelative(-8.53f, 6.335f)
                verticalLineToRelative(-0.032f)
                curveToRelative(0.063f, -2.674f, 0.954f, -5.284f, 2.61f, -7.385f)
                curveTo(7.67f, 2.324f, 9.772f, 1.21f, 12f, 1.21f)
                curveToRelative(2.228f, 0f, 4.36f, 1.114f, 5.92f, 3.055f)
                curveToRelative(1.56f, 1.942f, 2.515f, 4.616f, 2.61f, 7.417f)
                verticalLineToRelative(0.032f)
                lineToRelative(-0.031f, -0.032f)
                close()
            }
        }.build()
        return _Citroen!!
    }

@Suppress("ObjectPropertyName")
private var _Citroen: ImageVector? = null
