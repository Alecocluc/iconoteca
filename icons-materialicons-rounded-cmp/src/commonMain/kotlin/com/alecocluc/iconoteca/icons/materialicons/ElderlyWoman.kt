package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ElderlyWoman: ImageVector
    get() {
        if (_ElderlyWoman != null) {
            return _ElderlyWoman!!
        }
        _ElderlyWoman = ImageVector.Builder(
            name = "ElderlyWoman",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.52f, 11f)
                curveToRelative(-1.57f, 0f, -2.94f, -0.9f, -3.6f, -2.21f)
                lineToRelative(-0.79f, -1.67f)
                curveTo(14.12f, 7.1f, 13.63f, 6f, 12.34f, 6f)
                curveTo(8.72f, 6f, 6f, 16.69f, 6f, 19f)
                horizontalLineToRelative(2.5f)
                lineTo(7f, 21f)
                curveToRelative(-0.33f, 0.44f, -0.24f, 1.07f, 0.2f, 1.4f)
                curveToRelative(0.44f, 0.33f, 1.07f, 0.24f, 1.4f, -0.2f)
                lineTo(11f, 19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2.71f)
                curveToRelative(0f, -0.22f, -0.04f, -0.43f, -0.1f, -0.64f)
                lineTo(13f, 13f)
                lineToRelative(0.49f, -2.71f)
                arcTo(6.02f, 6.02f, 0f, false, false, 17f, 12.81f)
                verticalLineTo(13f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-10f)
                curveToRelative(0f, -0.79f, -0.62f, -1.5f, -1.48f, -1.5f)
                close()
                moveTo(11.6f, 2.91f)
                curveToRelative(-0.06f, 0.19f, -0.1f, 0.38f, -0.1f, 0.59f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                curveToRelative(-0.21f, 0f, -0.4f, 0.04f, -0.59f, 0.1f)
                curveToRelative(-0.15f, -0.35f, -0.5f, -0.6f, -0.91f, -0.6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                curveToRelative(0f, 0.41f, 0.25f, 0.76f, 0.6f, 0.91f)
                close()
            }
        }.build()
        return _ElderlyWoman!!
    }

@Suppress("ObjectPropertyName")
private var _ElderlyWoman: ImageVector? = null
