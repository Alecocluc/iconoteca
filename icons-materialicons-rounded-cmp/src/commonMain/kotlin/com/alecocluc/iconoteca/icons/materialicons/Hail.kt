package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Hail: ImageVector
    get() {
        if (_Hail != null) {
            return _Hail!!
        }
        _Hail = ImageVector.Builder(
            name = "Hail",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
                moveToRelative(5.95f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1.09f)
                curveToRelative(-0.02f, 0.15f, -0.21f, 4.06f, -3.95f, 5.31f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(10.1f)
                curveToRelative(-0.3f, 0.1f, -0.5f, 0.2f, -0.6f, 0.3f)
                curveToRelative(-0.46f, 0.36f, -1.17f, 0.87f, -1.36f, 2.67f)
                curveToRelative(-0.05f, 0.52f, -0.47f, 0.93f, -1f, 0.93f)
                arcToRelative(0.995f, 0.995f, 0f, false, true, -1f, -1.07f)
                curveToRelative(0.13f, -1.6f, 0.62f, -2.98f, 2.07f, -4.22f)
                curveTo(8.21f, 7.81f, 10f, 7f, 12f, 7f)
                reflectiveCurveToRelative(2.68f, -0.46f, 3.48f, -1.06f)
                curveToRelative(0.43f, -0.34f, 1.28f, -0.99f, 1.48f, -3.02f)
                arcToRelative(1f, 1f, 0f, false, true, 0.99f, -0.92f)
                close()
                moveTo(5f, 16f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                close()
            }
        }.build()
        return _Hail!!
    }

@Suppress("ObjectPropertyName")
private var _Hail: ImageVector? = null
