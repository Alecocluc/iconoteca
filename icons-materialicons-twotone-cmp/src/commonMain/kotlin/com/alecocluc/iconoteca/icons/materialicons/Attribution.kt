package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Attribution: ImageVector
    get() {
        if (_Attribution != null) {
            return _Attribution!!
        }
        _Attribution = ImageVector.Builder(
            name = "Attribution",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(-4.42f, 0f, -8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                reflectiveCurveToRelative(-3.58f, -8f, -8f, -8f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(12.83f, 8f, 12f, 8f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(11.17f, 5f, 12f, 5f)
                close()
                moveToRelative(2.75f, 9.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(19f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(9.88f)
                curveToRelative(0f, -0.92f, 1.84f, -1.38f, 2.75f, -1.38f)
                reflectiveCurveToRelative(2.75f, 0.47f, 2.75f, 1.38f)
                verticalLineToRelative(4.62f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.47f, 2f, 2f, 6.47f, 2f, 12f)
                reflectiveCurveToRelative(4.47f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.42f, 0f, -8f, -3.58f, -8f, -8f)
                reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.58f, 8f, 8f)
                reflectiveCurveToRelative(-3.58f, 8f, -8f, 8f)
                close()
                moveToRelative(0f, -11.5f)
                curveToRelative(-0.91f, 0f, -2.75f, 0.46f, -2.75f, 1.38f)
                verticalLineToRelative(4.62f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(19f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(9.88f)
                curveToRelative(0f, -0.91f, -1.84f, -1.38f, -2.75f, -1.38f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
        }.build()
        return _Attribution!!
    }

@Suppress("ObjectPropertyName")
private var _Attribution: ImageVector? = null
