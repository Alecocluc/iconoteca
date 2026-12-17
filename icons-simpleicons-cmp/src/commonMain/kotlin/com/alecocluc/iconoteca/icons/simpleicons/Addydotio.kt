package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Addydotio: ImageVector
    get() {
        if (_Addydotio != null) {
            return _Addydotio!!
        }
        _Addydotio = ImageVector.Builder(
            name = "Addydotio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 6.81f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.305f, -0.033f, -0.605f, -0.075f, -0.9f)
                curveTo(17.489f, 2.217f, 15f, 0f, 12f, 0f)
                reflectiveCurveTo(6.51f, 2.217f, 6.075f, 5.1f)
                arcTo(5.733f, 5.733f, 0f, false, false, 6f, 6f)
                verticalLineToRelative(0.81f)
                arcTo(5.987f, 5.987f, 0f, false, false, 3f, 12f)
                verticalLineToRelative(6f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, -1.655f, -1.345f, -3f, -3f, -3f)
                horizontalLineTo(9f)
                curveToRelative(-1.655f, 0f, -3f, -1.345f, -3f, -3f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.655f, 1.345f, -3f, 3f, -3f)
                horizontalLineToRelative(6f)
                curveToRelative(1.655f, 0f, 3f, 1.345f, 3f, 3f)
                verticalLineToRelative(1.5f)
                arcToRelative(3f, 3f, 0f, false, true, -1.5f, 2.597f)
                verticalLineTo(12f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(1.055f, 0f, 2.04f, -0.272f, 2.902f, -0.75f)
                arcTo(5.996f, 5.996f, 0f, false, false, 21f, 13.5f)
                verticalLineTo(12f)
                arcToRelative(5.987f, 5.987f, 0f, false, false, -3f, -5.19f)
                close()
                moveToRelative(-4.5f, 9.69f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                close()
                moveTo(9f, 6f)
                curveToRelative(0f, -0.548f, 0.15f, -1.06f, 0.408f, -1.5f)
                arcTo(2.998f, 2.998f, 0f, false, true, 12f, 3f)
                curveToRelative(1.106f, 0f, 2.077f, 0.605f, 2.592f, 1.5f)
                curveToRelative(0.258f, 0.44f, 0.408f, 0.952f, 0.408f, 1.5f)
                close()
            }
        }.build()
        return _Addydotio!!
    }

@Suppress("ObjectPropertyName")
private var _Addydotio: ImageVector? = null
