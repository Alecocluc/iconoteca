package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PanoramaWideAngle: ImageVector
    get() {
        if (_PanoramaWideAngle != null) {
            return _PanoramaWideAngle!!
        }
        _PanoramaWideAngle = ImageVector.Builder(
            name = "PanoramaWideAngle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 6f)
                curveToRelative(-2.45f, 0f, -4.71f, 0.2f, -7.29f, 0.64f)
                arcTo(21f, 21f, 0f, false, false, 4f, 12f)
                arcToRelative(21f, 21f, 0f, false, false, 0.71f, 5.36f)
                curveToRelative(2.58f, 0.44f, 4.84f, 0.64f, 7.29f, 0.64f)
                reflectiveCurveToRelative(4.71f, -0.2f, 7.29f, -0.64f)
                arcTo(21f, 21f, 0f, false, false, 20f, 12f)
                arcToRelative(21f, 21f, 0f, false, false, -0.71f, -5.36f)
                curveTo(16.71f, 6.2f, 14.45f, 6f, 12f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.13f, 5.78f)
                lineToRelative(-0.25f, -0.89f)
                lineToRelative(-0.93f, -0.16f)
                curveTo(17.22f, 4.24f, 14.73f, 4f, 12f, 4f)
                reflectiveCurveToRelative(-5.22f, 0.24f, -7.95f, 0.72f)
                lineToRelative(-0.93f, 0.16f)
                lineToRelative(-0.25f, 0.9f)
                curveTo(2.29f, 7.85f, 2f, 9.93f, 2f, 12f)
                reflectiveCurveToRelative(0.29f, 4.15f, 0.87f, 6.22f)
                lineToRelative(0.25f, 0.89f)
                lineToRelative(0.93f, 0.16f)
                curveToRelative(2.73f, 0.49f, 5.22f, 0.73f, 7.95f, 0.73f)
                reflectiveCurveToRelative(5.22f, -0.24f, 7.95f, -0.72f)
                lineToRelative(0.93f, -0.16f)
                lineToRelative(0.25f, -0.89f)
                curveToRelative(0.58f, -2.08f, 0.87f, -4.16f, 0.87f, -6.23f)
                reflectiveCurveToRelative(-0.29f, -4.15f, -0.87f, -6.22f)
                close()
                moveToRelative(-1.84f, 11.58f)
                curveToRelative(-2.58f, 0.44f, -4.84f, 0.64f, -7.29f, 0.64f)
                reflectiveCurveToRelative(-4.71f, -0.2f, -7.29f, -0.64f)
                arcTo(21f, 21f, 0f, false, true, 4f, 12f)
                arcToRelative(21f, 21f, 0f, false, true, 0.71f, -5.36f)
                curveTo(7.29f, 6.2f, 9.55f, 6f, 12f, 6f)
                reflectiveCurveToRelative(4.71f, 0.2f, 7.29f, 0.64f)
                arcTo(21f, 21f, 0f, false, true, 20f, 12f)
                arcToRelative(21f, 21f, 0f, false, true, -0.71f, 5.36f)
                close()
            }
        }.build()
        return _PanoramaWideAngle!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaWideAngle: ImageVector? = null
