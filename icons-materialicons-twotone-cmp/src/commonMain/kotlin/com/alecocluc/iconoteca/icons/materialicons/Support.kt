package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Support: ImageVector
    get() {
        if (_Support != null) {
            return _Support!!
        }
        _Support = ImageVector.Builder(
            name = "Support",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10.3f, 7.32f)
                lineTo(9.13f, 4.54f)
                arcToRelative(7.984f, 7.984f, 0f, false, false, -4.59f, 4.59f)
                lineToRelative(2.78f, 1.15f)
                curveToRelative(0.51f, -1.38f, 1.6f, -2.46f, 2.98f, -2.96f)
                close()
                moveToRelative(-2.98f, 6.4f)
                lineToRelative(-2.78f, 1.15f)
                curveToRelative(0.81f, 2.1f, 2.48f, 3.78f, 4.59f, 4.59f)
                lineToRelative(1.17f, -2.78f)
                arcToRelative(4.984f, 4.984f, 0f, false, true, -2.98f, -2.96f)
                close()
                moveToRelative(9.35f, -3.45f)
                lineToRelative(2.78f, -1.15f)
                arcToRelative(8.007f, 8.007f, 0f, false, false, -4.58f, -4.58f)
                lineToRelative(-1.15f, 2.78f)
                curveToRelative(1.37f, 0.51f, 2.45f, 1.58f, 2.95f, 2.95f)
                close()
                moveToRelative(0.01f, 3.44f)
                arcToRelative(5.004f, 5.004f, 0f, false, true, -2.95f, 2.97f)
                lineToRelative(1.15f, 2.78f)
                curveToRelative(2.1f, -0.81f, 3.77f, -2.48f, 4.58f, -4.58f)
                lineToRelative(-2.78f, -1.17f)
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
                moveToRelative(2.87f, 2.54f)
                curveToRelative(2.1f, 0.81f, 3.77f, 2.48f, 4.58f, 4.58f)
                lineToRelative(-2.78f, 1.15f)
                arcToRelative(4.982f, 4.982f, 0f, false, false, -2.95f, -2.94f)
                lineToRelative(1.15f, -2.79f)
                close()
                moveToRelative(-5.74f, 0f)
                lineToRelative(1.17f, 2.78f)
                arcToRelative(5f, 5f, 0f, false, false, -2.98f, 2.97f)
                lineTo(4.54f, 9.13f)
                arcToRelative(7.984f, 7.984f, 0f, false, true, 4.59f, -4.59f)
                close()
                moveToRelative(0f, 14.92f)
                arcToRelative(8.013f, 8.013f, 0f, false, true, -4.59f, -4.59f)
                lineToRelative(2.78f, -1.15f)
                arcToRelative(4.968f, 4.968f, 0f, false, false, 2.97f, 2.96f)
                lineToRelative(-1.16f, 2.78f)
                close()
                moveTo(9f, 12f)
                curveToRelative(0f, -1.66f, 1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                close()
                moveToRelative(5.88f, 7.46f)
                lineToRelative(-1.15f, -2.78f)
                arcToRelative(4.978f, 4.978f, 0f, false, false, 2.95f, -2.97f)
                lineToRelative(2.78f, 1.17f)
                arcToRelative(8.007f, 8.007f, 0f, false, true, -4.58f, 4.58f)
                close()
            }
        }.build()
        return _Support!!
    }

@Suppress("ObjectPropertyName")
private var _Support: ImageVector? = null
