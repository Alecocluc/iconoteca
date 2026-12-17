package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Policy: ImageVector
    get() {
        if (_Policy != null) {
            return _Policy!!
        }
        _Policy = ImageVector.Builder(
            name = "Policy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 6.3f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.52f, 2.98f, 8.69f, 7f, 9.93f)
                curveToRelative(1.74f, -0.53f, 3.28f, -1.62f, 4.47f, -3.04f)
                lineToRelative(-1.72f, -1.72f)
                arcToRelative(4.994f, 4.994f, 0f, false, true, -6.29f, -0.64f)
                arcToRelative(5.003f, 5.003f, 0f, false, true, 0f, -7.07f)
                arcToRelative(5.003f, 5.003f, 0f, false, true, 7.07f, 0f)
                arcToRelative(5.006f, 5.006f, 0f, false, true, 0.64f, 6.29f)
                lineToRelative(1.45f, 1.45f)
                curveTo(18.49f, 14.65f, 19f, 12.85f, 19f, 11f)
                verticalLineTo(6.3f)
                lineToRelative(-7f, -3.11f)
                lineTo(5f, 6.3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1f)
                lineTo(3f, 5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 5.55f, 3.84f, 10.74f, 9f, 12f)
                curveToRelative(0.65f, -0.16f, 1.27f, -0.38f, 1.87f, -0.65f)
                curveToRelative(1.8f, -0.82f, 3.36f, -2.13f, 4.57f, -3.74f)
                curveTo(20.04f, 16.46f, 21f, 13.77f, 21f, 11f)
                verticalLineTo(5f)
                lineToRelative(-9f, -4f)
                close()
                moveToRelative(7f, 10f)
                curveToRelative(0f, 1.85f, -0.51f, 3.65f, -1.38f, 5.21f)
                lineToRelative(-1.45f, -1.45f)
                arcToRelative(4.994f, 4.994f, 0f, false, false, -0.64f, -6.29f)
                arcToRelative(5.003f, 5.003f, 0f, false, false, -7.07f, 0f)
                arcToRelative(5.003f, 5.003f, 0f, false, false, 0f, 7.07f)
                arcToRelative(5.006f, 5.006f, 0f, false, false, 6.29f, 0.64f)
                lineToRelative(1.72f, 1.72f)
                curveToRelative(-1.19f, 1.42f, -2.73f, 2.51f, -4.47f, 3.04f)
                curveToRelative(-4.02f, -1.25f, -7f, -5.42f, -7f, -9.94f)
                verticalLineTo(6.3f)
                lineToRelative(7f, -3.11f)
                lineToRelative(7f, 3.11f)
                verticalLineTo(11f)
                close()
                moveToRelative(-4f, 1f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                close()
            }
        }.build()
        return _Policy!!
    }

@Suppress("ObjectPropertyName")
private var _Policy: ImageVector? = null
