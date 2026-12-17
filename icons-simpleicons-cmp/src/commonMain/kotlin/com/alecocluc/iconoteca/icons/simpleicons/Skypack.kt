package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Skypack: ImageVector
    get() {
        if (_Skypack != null) {
            return _Skypack!!
        }
        _Skypack = ImageVector.Builder(
            name = "Skypack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.82f, 11.27f)
                lineToRelative(-5.997f, -2.994f)
                lineToRelative(5.999f, -2.993f)
                curveToRelative(0.28f, -0.14f, 0.453f, -0.42f, 0.453f, -0.734f)
                arcToRelative(0.815f, 0.815f, 0f, false, false, -0.454f, -0.735f)
                lineTo(12.366f, 0.087f)
                arcToRelative(0.814f, 0.814f, 0f, false, false, -0.733f, 0f)
                lineTo(4.178f, 3.814f)
                arcToRelative(0.815f, 0.815f, 0f, false, false, -0.453f, 0.735f)
                verticalLineToRelative(7.454f)
                curveToRelative(0f, 0.28f, 0.15f, 0.548f, 0.384f, 0.699f)
                lineToRelative(0.07f, 0.034f)
                lineToRelative(5.998f, 2.994f)
                lineToRelative(-5.999f, 2.993f)
                arcToRelative(0.815f, 0.815f, 0f, false, false, -0.453f, 0.734f)
                curveToRelative(0f, 0.314f, 0.174f, 0.594f, 0.453f, 0.735f)
                lineToRelative(7.455f, 3.727f)
                arcToRelative(0.814f, 0.814f, 0f, false, false, 0.361f, 0.081f)
                arcToRelative(0.814f, 0.814f, 0f, false, false, 0.361f, -0.081f)
                lineToRelative(7.454f, -3.727f)
                curveToRelative(0.28f, -0.14f, 0.455f, -0.42f, 0.455f, -0.735f)
                verticalLineToRelative(-7.454f)
                arcToRelative(0.785f, 0.785f, 0f, false, false, -0.443f, -0.733f)
                close()
                moveToRelative(-7.814f, -9.54f)
                lineToRelative(5.625f, 2.819f)
                lineToRelative(-5.625f, 2.818f)
                lineTo(6.38f, 4.55f)
                close()
                moveToRelative(-6.64f, 4.135f)
                lineToRelative(4.811f, 2.41f)
                lineToRelative(-4.81f, 2.412f)
                close()
                moveToRelative(1.014f, 6.138f)
                lineToRelative(5.626f, -2.819f)
                lineToRelative(5.625f, 2.82f)
                lineToRelative(-5.625f, 2.818f)
                close()
                moveToRelative(4.81f, 5.044f)
                verticalLineToRelative(4.81f)
                lineToRelative(-4.81f, -2.41f)
                close()
                moveToRelative(7.455f, 1.91f)
                lineToRelative(-5.824f, 2.911f)
                verticalLineToRelative(-5.625f)
                lineToRelative(5.824f, -2.912f)
                verticalLineToRelative(5.625f)
                close()
            }
        }.build()
        return _Skypack!!
    }

@Suppress("ObjectPropertyName")
private var _Skypack: ImageVector? = null
