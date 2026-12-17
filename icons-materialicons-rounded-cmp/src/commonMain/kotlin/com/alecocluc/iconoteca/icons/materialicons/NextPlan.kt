package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NextPlan: ImageVector
    get() {
        if (_NextPlan != null) {
            return _NextPlan!!
        }
        _NextPlan = ImageVector.Builder(
            name = "NextPlan",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(6f, 11.97f)
                horizontalLineToRelative(-5f)
                lineToRelative(2.26f, -2.26f)
                arcToRelative(4.94f, 4.94f, 0f, false, false, -3.76f, -1.74f)
                curveToRelative(-2.37f, 0f, -4.35f, 1.66f, -4.86f, 3.88f)
                lineToRelative(-0.96f, -0.32f)
                curveToRelative(0.64f, -2.62f, 3f, -4.56f, 5.82f, -4.56f)
                curveToRelative(1.78f, 0f, 3.37f, 0.79f, 4.47f, 2.03f)
                lineTo(18f, 8.97f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _NextPlan!!
    }

@Suppress("ObjectPropertyName")
private var _NextPlan: ImageVector? = null
