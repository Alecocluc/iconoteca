package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NextPlan: ImageVector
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
                moveToRelative(0f, 18f)
                curveToRelative(-4.42f, 0f, -8f, -3.58f, -8f, -8f)
                reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.58f, 8f, 8f)
                reflectiveCurveToRelative(-3.58f, 8f, -8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.97f, 11.03f)
                curveTo(14.87f, 9.79f, 13.28f, 9f, 11.5f, 9f)
                curveToRelative(-2.82f, 0f, -5.18f, 1.95f, -5.82f, 4.56f)
                lineToRelative(0.96f, 0.32f)
                curveTo(7.15f, 11.66f, 9.13f, 10f, 11.5f, 10f)
                curveToRelative(1.51f, 0f, 2.85f, 0.68f, 3.76f, 1.74f)
                lineTo(13f, 14f)
                horizontalLineToRelative(5f)
                verticalLineTo(9f)
                lineToRelative(-2.03f, 2.03f)
                close()
            }
        }.build()
        return _NextPlan!!
    }

@Suppress("ObjectPropertyName")
private var _NextPlan: ImageVector? = null
