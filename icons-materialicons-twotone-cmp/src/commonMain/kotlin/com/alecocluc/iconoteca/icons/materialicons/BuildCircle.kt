package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BuildCircle: ImageVector
    get() {
        if (_BuildCircle != null) {
            return _BuildCircle!!
        }
        _BuildCircle = ImageVector.Builder(
            name = "BuildCircle",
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
                curveToRelative(-4.41f, 0f, -8f, 3.59f, -8f, 8f)
                reflectiveCurveToRelative(3.59f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.59f, 8f, -8f)
                reflectiveCurveToRelative(-3.59f, -8f, -8f, -8f)
                close()
            }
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
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.68f, 7.76f)
                arcToRelative(3.468f, 3.468f, 0f, false, false, -4.1f, -0.59f)
                lineToRelative(2.35f, 2.35f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-2.35f, -2.35f)
                curveToRelative(-0.71f, 1.32f, -0.52f, 2.99f, 0.59f, 4.1f)
                curveToRelative(0.98f, 0.98f, 2.4f, 1.24f, 3.62f, 0.81f)
                lineToRelative(3.41f, 3.41f)
                curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0f)
                lineToRelative(1.4f, -1.4f)
                curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(-3.41f, -3.41f)
                curveToRelative(0.43f, -1.23f, 0.17f, -2.64f, -0.81f, -3.62f)
                close()
            }
        }.build()
        return _BuildCircle!!
    }

@Suppress("ObjectPropertyName")
private var _BuildCircle: ImageVector? = null
