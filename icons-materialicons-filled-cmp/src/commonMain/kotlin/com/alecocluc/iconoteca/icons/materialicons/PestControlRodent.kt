package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PestControlRodent: ImageVector
    get() {
        if (_PestControlRodent != null) {
            return _PestControlRodent!!
        }
        _PestControlRodent = ImageVector.Builder(
            name = "PestControlRodent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.31f, 17.38f)
                lineToRelative(-2.39f, -2.13f)
                curveToRelative(0.52f, -2.36f, -1.36f, -4.25f, -3.42f, -4.25f)
                curveToRelative(-1.16f, 0f, -3.5f, 0.9f, -3.5f, 3.5f)
                curveToRelative(0f, 0.97f, 0.39f, 1.84f, 1.03f, 2.47f)
                lineToRelative(-0.71f, 0.71f)
                arcTo(4.457f, 4.457f, 0f, false, true, 11f, 14.5f)
                curveToRelative(0f, -1.7f, 0.96f, -3.17f, 2.35f, -3.93f)
                arcToRelative(5f, 5f, 0f, false, false, -2.28f, -0.57f)
                curveToRelative(-2.38f, 0f, -4.37f, 1.65f, -4.91f, 3.87f)
                arcTo(2.997f, 2.997f, 0f, false, true, 4f, 11f)
                curveToRelative(0f, -1.66f, 1.34f, -3f, 3f, -3f)
                horizontalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                reflectiveCurveToRelative(-0.22f, 0.5f, -0.5f, 0.5f)
                horizontalLineTo(7f)
                arcToRelative(5.002f, 5.002f, 0f, false, false, -1f, 9.9f)
                verticalLineToRelative(0.03f)
                curveTo(6f, 18.73f, 8.27f, 21f, 11.07f, 21f)
                horizontalLineToRelative(8.86f)
                curveToRelative(1.87f, 0f, 2.81f, -2.34f, 1.38f, -3.62f)
                close()
                moveTo(18f, 19f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _PestControlRodent!!
    }

@Suppress("ObjectPropertyName")
private var _PestControlRodent: ImageVector? = null
