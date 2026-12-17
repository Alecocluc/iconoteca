package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.OilBarrel: ImageVector
    get() {
        if (_OilBarrel != null) {
            return _OilBarrel!!
        }
        _OilBarrel = ImageVector.Builder(
            name = "OilBarrel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 11f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-6f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                verticalLineTo(5f)
                horizontalLineTo(7f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(5f, -2.5f)
                curveToRelative(2.47f, 2.86f, 3f, 3.24f, 3f, 4.55f)
                curveToRelative(0f, 1.63f, -1.34f, 2.95f, -3f, 2.95f)
                reflectiveCurveToRelative(-3f, -1.32f, -3f, -2.95f)
                curveToRelative(0f, -1.3f, 0.52f, -1.67f, 3f, -4.55f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 16f)
                curveToRelative(1.66f, 0f, 3f, -1.32f, 3f, -2.95f)
                curveToRelative(0f, -1.31f, -0.53f, -1.69f, -3f, -4.55f)
                curveToRelative(-2.48f, 2.88f, -3f, 3.25f, -3f, 4.55f)
                curveTo(9f, 14.68f, 10.34f, 16f, 12f, 16f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 13f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(16f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(-3f, -2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                verticalLineToRelative(6f)
                horizontalLineTo(7f)
                verticalLineToRelative(-6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _OilBarrel!!
    }

@Suppress("ObjectPropertyName")
private var _OilBarrel: ImageVector? = null
