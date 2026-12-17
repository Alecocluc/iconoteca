package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoFood: ImageVector
    get() {
        if (_NoFood != null) {
            return _NoFood!!
        }
        _NoFood = ImageVector.Builder(
            name = "NoFood",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 22f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(2f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(13f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                close()
                moveToRelative(6.89f, -15.9f)
                curveToRelative(0.06f, -0.59f, -0.4f, -1.1f, -0.99f, -1.1f)
                horizontalLineTo(18f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3.9f)
                curveToRelative(-0.59f, 0f, -1.05f, 0.51f, -1f, 1.1f)
                lineToRelative(0.24f, 2.41f)
                lineTo(18f, 15.17f)
                lineToRelative(3.62f, 3.62f)
                lineTo(22.89f, 6.1f)
                close()
                moveToRelative(-1.7f, 16.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(12f, 12f)
                lineTo(9.01f, 9.01f)
                lineToRelative(-6.2f, -6.2f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveTo(1f, 3.2f, 1f, 3.83f, 1.39f, 4.22f)
                lineToRelative(4.99f, 4.99f)
                curveToRelative(-2.56f, 0.54f, -4.76f, 2.08f, -5.28f, 4.63f)
                curveToRelative(-0.11f, 0.61f, 0.39f, 1.16f, 1f, 1.16f)
                horizontalLineToRelative(10.07f)
                lineToRelative(2f, 2f)
                horizontalLineTo(2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(13f)
                curveToRelative(0.32f, 0f, 0.59f, -0.16f, 0.78f, -0.4f)
                lineToRelative(4f, 4f)
                curveToRelative(0.39f, 0.4f, 1.02f, 0.4f, 1.41f, 0.01f)
                close()
            }
        }.build()
        return _NoFood!!
    }

@Suppress("ObjectPropertyName")
private var _NoFood: ImageVector? = null
