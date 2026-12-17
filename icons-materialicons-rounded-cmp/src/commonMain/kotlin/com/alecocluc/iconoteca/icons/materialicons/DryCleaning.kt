package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DryCleaning: ImageVector
    get() {
        if (_DryCleaning != null) {
            return _DryCleaning!!
        }
        _DryCleaning = ImageVector.Builder(
            name = "DryCleaning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.56f, 11.36f)
                lineTo(13f, 8.44f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                curveToRelative(0.38f, 0f, 0.72f, 0.22f, 0.88f, 0.53f)
                curveToRelative(0.16f, 0.31f, 0.51f, 0.47f, 0.85f, 0.47f)
                curveToRelative(0.74f, 0f, 1.26f, -0.79f, 0.91f, -1.44f)
                curveToRelative(-0.6f, -1.1f, -1.86f, -1.78f, -3.24f, -1.51f)
                curveToRelative(-1.17f, 0.23f, -2.12f, 1.2f, -2.34f, 2.37f)
                curveToRelative(-0.29f, 1.56f, 0.61f, 2.93f, 1.94f, 3.4f)
                verticalLineToRelative(0.63f)
                lineToRelative(-6.56f, 2.92f)
                curveToRelative(-0.88f, 0.38f, -1.44f, 1.25f, -1.44f, 2.2f)
                verticalLineToRelative(0.01f)
                curveTo(3f, 14.92f, 4.08f, 16f, 5.42f, 16f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1.58f)
                curveToRelative(1.34f, 0f, 2.42f, -1.08f, 2.42f, -2.42f)
                verticalLineToRelative(-0.01f)
                curveToRelative(0f, -0.95f, -0.56f, -1.82f, -1.44f, -2.21f)
                close()
                moveTo(18.58f, 14f)
                horizontalLineToRelative(-1.86f)
                curveToRelative(-0.35f, -0.6f, -0.98f, -1f, -1.72f, -1f)
                horizontalLineTo(9f)
                curveToRelative(-0.74f, 0f, -1.38f, 0.4f, -1.72f, 1f)
                horizontalLineTo(5.42f)
                curveToRelative(-0.46f, 0f, -0.58f, -0.65f, -0.17f, -0.81f)
                lineToRelative(6.75f, -3f)
                lineToRelative(6.75f, 3f)
                curveToRelative(0.42f, 0.19f, 0.28f, 0.81f, -0.17f, 0.81f)
                close()
            }
        }.build()
        return _DryCleaning!!
    }

@Suppress("ObjectPropertyName")
private var _DryCleaning: ImageVector? = null
