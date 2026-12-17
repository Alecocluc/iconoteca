package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Obb: ImageVector
    get() {
        if (_Obb != null) {
            return _Obb!!
        }
        _Obb = ImageVector.Builder(
            name = "Obb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.375f, 9.305f)
                lineToRelative(-1.123f, 1.226f)
                curveToRelative(0.304f, 0.426f, 0.471f, 0.934f, 0.471f, 1.469f)
                curveToRelative(0f, 0.679f, -0.264f, 1.317f, -0.744f, 1.797f)
                reflectiveCurveToRelative(-1.118f, 0.744f, -1.797f, 0.744f)
                arcToRelative(2.525f, 2.525f, 0f, false, true, -1.797f, -0.744f)
                arcTo(2.524f, 2.524f, 0f, false, true, 1.641f, 12f)
                arcToRelative(2.543f, 2.543f, 0f, false, true, 2.496f, -2.54f)
                lineToRelative(1.32f, -1.44f)
                arcToRelative(4.176f, 4.176f, 0f, false, false, -1.275f, -0.202f)
                arcTo(4.187f, 4.187f, 0f, false, false, 0f, 12f)
                curveToRelative(0f, 1.117f, 0.435f, 2.167f, 1.225f, 2.957f)
                reflectiveCurveToRelative(1.84f, 1.225f, 2.957f, 1.225f)
                arcToRelative(4.153f, 4.153f, 0f, false, false, 2.957f, -1.225f)
                arcTo(4.154f, 4.154f, 0f, false, false, 8.364f, 12f)
                curveToRelative(0f, -0.998f, -0.35f, -1.941f, -0.989f, -2.695f)
                moveTo(5.983f, 8.082f)
                verticalLineToRelative(-0.005f)
                lineTo(3.076f, 11.24f)
                horizontalLineToRelative(1.949f)
                lineToRelative(2.897f, -3.16f)
                horizontalLineTo(5.983f)
                moveToRelative(5.39f, 4.516f)
                horizontalLineToRelative(2.29f)
                curveToRelative(0.314f, 0f, 0.954f, 0.043f, 0.954f, 0.934f)
                curveToRelative(0f, 1.087f, -0.764f, 1.108f, -1.269f, 1.108f)
                horizontalLineToRelative(-1.975f)
                close()
                moveToRelative(0f, -3.162f)
                horizontalLineToRelative(1.998f)
                curveToRelative(0.583f, 0f, 1.044f, 0.217f, 1.044f, 0.902f)
                curveToRelative(0f, 0.63f, -0.416f, 0.902f, -1.134f, 0.902f)
                horizontalLineToRelative(-1.908f)
                close()
                moveToRelative(-1.684f, 6.563f)
                horizontalLineToRelative(3.693f)
                curveToRelative(0.516f, 0f, 1.425f, -0.076f, 1.987f, -0.544f)
                curveToRelative(0.73f, -0.608f, 0.853f, -1.26f, 0.853f, -1.673f)
                curveToRelative(0f, -0.945f, -0.494f, -1.64f, -0.977f, -2f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, 0.775f, -1.63f)
                curveToRelative(0f, -0.325f, -0.157f, -2.075f, -2.952f, -2.075f)
                horizontalLineToRelative(-3.38f)
                verticalLineToRelative(7.922f)
                moveToRelative(9.463f, -3.401f)
                horizontalLineToRelative(2.29f)
                curveToRelative(0.314f, 0f, 0.954f, 0.043f, 0.954f, 0.934f)
                curveToRelative(0f, 1.087f, -0.764f, 1.108f, -1.269f, 1.108f)
                horizontalLineToRelative(-1.975f)
                close()
                moveToRelative(0f, -3.162f)
                horizontalLineToRelative(1.998f)
                curveToRelative(0.583f, 0f, 1.044f, 0.217f, 1.044f, 0.901f)
                curveToRelative(0f, 0.63f, -0.415f, 0.902f, -1.134f, 0.902f)
                horizontalLineToRelative(-1.908f)
                close()
                moveToRelative(-1.684f, 6.563f)
                horizontalLineToRelative(3.693f)
                curveToRelative(0.516f, 0f, 1.426f, -0.076f, 1.987f, -0.544f)
                curveToRelative(0.73f, -0.608f, 0.853f, -1.26f, 0.853f, -1.673f)
                curveToRelative(0f, -0.945f, -0.494f, -1.64f, -0.977f, -2f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, 0.775f, -1.63f)
                curveToRelative(0f, -0.325f, -0.157f, -2.075f, -2.952f, -2.075f)
                horizontalLineToRelative(-3.38f)
                lineToRelative(0.001f, 7.922f)
            }
        }.build()
        return _Obb!!
    }

@Suppress("ObjectPropertyName")
private var _Obb: ImageVector? = null
