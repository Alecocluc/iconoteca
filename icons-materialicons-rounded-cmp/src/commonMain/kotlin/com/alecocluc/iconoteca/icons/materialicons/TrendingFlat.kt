package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TrendingFlat: ImageVector
    get() {
        if (_TrendingFlat != null) {
            return _TrendingFlat!!
        }
        _TrendingFlat = ImageVector.Builder(
            name = "TrendingFlat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.65f, 11.65f)
                lineToRelative(-2.79f, -2.79f)
                arcToRelative(0.501f, 0.501f, 0f, false, false, -0.86f, 0.35f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(1.79f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f)
                lineToRelative(2.79f, -2.79f)
                curveToRelative(0.2f, -0.19f, 0.2f, -0.51f, 0.01f, -0.7f)
                close()
            }
        }.build()
        return _TrendingFlat!!
    }

@Suppress("ObjectPropertyName")
private var _TrendingFlat: ImageVector? = null
