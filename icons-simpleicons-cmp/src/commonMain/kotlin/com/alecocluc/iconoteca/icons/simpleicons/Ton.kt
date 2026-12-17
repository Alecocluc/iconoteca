package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ton: ImageVector
    get() {
        if (_Ton != null) {
            return _Ton!!
        }
        _Ton = ImageVector.Builder(
            name = "Ton",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveTo(7.902f, 6.697f)
                horizontalLineToRelative(8.196f)
                curveToRelative(1.505f, 0f, 2.462f, 1.628f, 1.705f, 2.94f)
                lineToRelative(-5.059f, 8.765f)
                arcToRelative(0.86f, 0.86f, 0f, false, true, -1.488f, 0f)
                lineTo(6.199f, 9.637f)
                curveToRelative(-0.758f, -1.314f, 0.197f, -2.94f, 1.703f, -2.94f)
                close()
                moveToRelative(4.844f, 1.496f)
                verticalLineToRelative(7.58f)
                lineToRelative(1.102f, -2.128f)
                lineToRelative(2.656f, -4.756f)
                arcToRelative(0.465f, 0.465f, 0f, false, false, -0.408f, -0.696f)
                horizontalLineToRelative(-3.35f)
                close()
                moveTo(7.9f, 8.195f)
                arcToRelative(0.464f, 0.464f, 0f, false, false, -0.408f, 0.694f)
                lineToRelative(2.658f, 4.754f)
                lineToRelative(1.102f, 2.13f)
                verticalLineTo(8.195f)
                horizontalLineTo(7.9f)
                close()
            }
        }.build()
        return _Ton!!
    }

@Suppress("ObjectPropertyName")
private var _Ton: ImageVector? = null
