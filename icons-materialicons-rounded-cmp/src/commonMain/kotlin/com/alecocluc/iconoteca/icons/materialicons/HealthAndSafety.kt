package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HealthAndSafety: ImageVector
    get() {
        if (_HealthAndSafety != null) {
            return _HealthAndSafety!!
        }
        _HealthAndSafety = ImageVector.Builder(
            name = "HealthAndSafety",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 13f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(8.67f, 10f, 9.5f, 10f)
                horizontalLineToRelative(1f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(0.8f, -10.74f)
                lineToRelative(-6f, 2.25f)
                curveTo(4.52f, 4.81f, 4f, 5.55f, 4f, 6.39f)
                verticalLineToRelative(4.7f)
                curveToRelative(0f, 5.05f, 3.41f, 9.76f, 8f, 10.91f)
                curveToRelative(4.59f, -1.15f, 8f, -5.86f, 8f, -10.91f)
                verticalLineToRelative(-4.7f)
                arcToRelative(2f, 2f, 0f, false, false, -1.3f, -1.87f)
                lineToRelative(-6f, -2.25f)
                curveToRelative(-0.45f, -0.18f, -0.95f, -0.18f, -1.4f, -0.01f)
                close()
            }
        }.build()
        return _HealthAndSafety!!
    }

@Suppress("ObjectPropertyName")
private var _HealthAndSafety: ImageVector? = null
