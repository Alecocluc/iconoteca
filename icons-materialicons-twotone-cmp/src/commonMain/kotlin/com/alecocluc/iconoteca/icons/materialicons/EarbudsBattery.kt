package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EarbudsBattery: ImageVector
    get() {
        if (_EarbudsBattery != null) {
            return _EarbudsBattery!!
        }
        _EarbudsBattery = ImageVector.Builder(
            name = "EarbudsBattery",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(18f, 9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.62f, 6f)
                curveTo(8.76f, 6f, 7.25f, 7.51f, 7.25f, 9.38f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 1.04f, -0.84f, 1.88f, -1.88f, 1.88f)
                reflectiveCurveToRelative(-1.87f, -0.85f, -1.87f, -1.89f)
                verticalLineToRelative(-4.7f)
                curveToRelative(0.16f, 0.05f, 0.33f, 0.08f, 0.5f, 0.08f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                verticalLineToRelative(6.62f)
                curveTo(2f, 16.49f, 3.51f, 18f, 5.38f, 18f)
                reflectiveCurveToRelative(3.38f, -1.51f, 3.38f, -3.38f)
                verticalLineTo(9.38f)
                curveToRelative(0f, -1.04f, 0.84f, -1.88f, 1.88f, -1.88f)
                reflectiveCurveToRelative(1.88f, 0.84f, 1.88f, 1.88f)
                verticalLineToRelative(4.7f)
                curveToRelative(-0.18f, -0.05f, -0.35f, -0.08f, -0.52f, -0.08f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                verticalLineTo(9.38f)
                curveTo(14f, 7.51f, 12.49f, 6f, 10.62f, 6f)
                close()
                moveTo(21f, 7f)
                horizontalLineToRelative(-1f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-1f, 9f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                close()
            }
        }.build()
        return _EarbudsBattery!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudsBattery: ImageVector? = null
