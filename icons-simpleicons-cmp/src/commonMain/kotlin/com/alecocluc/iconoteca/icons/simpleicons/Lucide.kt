package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lucide: ImageVector
    get() {
        if (_Lucide != null) {
            return _Lucide!!
        }
        _Lucide = ImageVector.Builder(
            name = "Lucide",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.483f, 1.123f)
                arcToRelative(1.09f, 1.09f, 0f, false, false, -0.752f, 0.362f)
                arcToRelative(1.09f, 1.09f, 0f, false, false, 0.088f, 1.54f)
                arcToRelative(11.956f, 11.956f, 0f, false, true, 4f, 8.946f)
                arcToRelative(7.62f, 7.62f, 0f, false, true, -7.637f, 7.636f)
                arcToRelative(7.62f, 7.62f, 0f, false, true, -7.637f, -7.636f)
                arcToRelative(3.255f, 3.255f, 0f, false, true, 3.273f, -3.273f)
                curveToRelative(1.82f, 0f, 3.273f, 1.45f, 3.273f, 3.273f)
                arcToRelative(1.09f, 1.09f, 0f, false, false, 1.09f, 1.09f)
                arcToRelative(1.09f, 1.09f, 0f, false, false, 1.092f, -1.09f)
                curveToRelative(0f, -3f, -2.455f, -5.455f, -5.455f, -5.455f)
                reflectiveCurveToRelative(-5.454f, 2.455f, -5.454f, 5.455f)
                curveToRelative(0f, 5.408f, 4.408f, 9.818f, 9.818f, 9.818f)
                curveToRelative(5.41f, 0f, 9.818f, -4.41f, 9.818f, -9.818f)
                arcTo(14.16f, 14.16f, 0f, false, false, 19.272f, 1.4f)
                arcToRelative(1.09f, 1.09f, 0f, false, false, -0.789f, -0.277f)
                close()
                moveTo(9.818f, 2.15f)
                curveTo(4.408f, 2.151f, 0f, 6.561f, 0f, 11.97f)
                arcToRelative(14.16f, 14.16f, 0f, false, false, 4.8f, 10.637f)
                arcToRelative(1.09f, 1.09f, 0f, false, false, 1.54f, -0.096f)
                arcToRelative(1.09f, 1.09f, 0f, false, false, -0.095f, -1.54f)
                arcToRelative(11.957f, 11.957f, 0f, false, true, -4.063f, -9f)
                arcToRelative(7.62f, 7.62f, 0f, false, true, 7.636f, -7.637f)
                arcToRelative(7.62f, 7.62f, 0f, false, true, 7.637f, 7.636f)
                arcToRelative(3.256f, 3.256f, 0f, false, true, -3.273f, 3.273f)
                arcToRelative(3.256f, 3.256f, 0f, false, true, -3.273f, -3.273f)
                arcToRelative(1.09f, 1.09f, 0f, false, false, -1.09f, -1.09f)
                arcToRelative(1.09f, 1.09f, 0f, false, false, -1.092f, 1.09f)
                curveToRelative(0f, 3f, 2.455f, 5.455f, 5.455f, 5.455f)
                reflectiveCurveToRelative(5.454f, -2.455f, 5.454f, -5.455f)
                curveToRelative(0f, -5.408f, -4.408f, -9.818f, -9.818f, -9.818f)
                close()
            }
        }.build()
        return _Lucide!!
    }

@Suppress("ObjectPropertyName")
private var _Lucide: ImageVector? = null
