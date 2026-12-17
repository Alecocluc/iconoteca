package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Producthunt: ImageVector
    get() {
        if (_Producthunt != null) {
            return _Producthunt!!
        }
        _Producthunt = ImageVector.Builder(
            name = "Producthunt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.604f, 8.4f)
                horizontalLineToRelative(-3.405f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.405f)
                curveToRelative(0.995f, 0f, 1.801f, -0.806f, 1.801f, -1.801f)
                curveToRelative(0f, -0.993f, -0.805f, -1.799f, -1.801f, -1.799f)
                close()
                moveTo(12f, 0f)
                curveTo(5.372f, 0f, 0f, 5.372f, 0f, 12f)
                reflectiveCurveToRelative(5.372f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.372f, 12f, -12f)
                reflectiveCurveTo(18.628f, 0f, 12f, 0f)
                close()
                moveToRelative(1.604f, 14.4f)
                horizontalLineToRelative(-3.405f)
                verticalLineTo(18f)
                horizontalLineTo(7.801f)
                verticalLineTo(6f)
                horizontalLineToRelative(5.804f)
                curveToRelative(2.319f, 0f, 4.2f, 1.88f, 4.2f, 4.199f)
                curveToRelative(0f, 2.321f, -1.881f, 4.201f, -4.201f, 4.201f)
                close()
            }
        }.build()
        return _Producthunt!!
    }

@Suppress("ObjectPropertyName")
private var _Producthunt: ImageVector? = null
