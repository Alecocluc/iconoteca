package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TireRepair: ImageVector
    get() {
        if (_TireRepair != null) {
            return _TireRepair!!
        }
        _TireRepair = ImageVector.Builder(
            name = "TireRepair",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 7f)
                arcToRelative(1.003f, 1.003f, 0f, false, false, 1.71f, 0.71f)
                curveToRelative(0.4f, -0.4f, 1.04f, -2.46f, 1.04f, -2.46f)
                reflectiveCurveToRelative(-2.06f, 0.64f, -2.46f, 1.04f)
                curveToRelative(-0.18f, 0.18f, -0.29f, 0.43f, -0.29f, 0.71f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 2f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                curveToRelative(0f, 2.05f, 1.23f, 3.81f, 3f, 4.58f)
                verticalLineTo(12f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(3.009f, 3.009f, 0f, false, false, -4f, -2.83f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.65f, 1.35f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.35f, 3f, -3f)
                verticalLineToRelative(-5f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-0.42f)
                curveToRelative(1.77f, -0.77f, 3f, -2.53f, 3f, -4.58f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                close()
                moveTo(6f, 19.5f)
                lineToRelative(-2f, -2f)
                verticalLineToRelative(-2.83f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(2.83f)
                close()
                moveToRelative(0f, -5f)
                lineToRelative(-2f, -2f)
                verticalLineTo(9.67f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(2.83f)
                close()
                moveToRelative(0f, -5f)
                lineToRelative(-2f, -2f)
                verticalLineTo(4.67f)
                lineToRelative(2f, 2f)
                verticalLineTo(9.5f)
                close()
                moveToRelative(4f, 8f)
                lineToRelative(-2f, 2f)
                verticalLineToRelative(-2.83f)
                lineToRelative(2f, -2f)
                verticalLineToRelative(2.83f)
                close()
                moveToRelative(0f, -5f)
                lineToRelative(-2f, 2f)
                verticalLineToRelative(-2.83f)
                lineToRelative(2f, -2f)
                verticalLineToRelative(2.83f)
                close()
                moveToRelative(0f, -5f)
                lineToRelative(-2f, 2f)
                verticalLineTo(6.67f)
                lineToRelative(2f, -2f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(9f, 2.5f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                reflectiveCurveToRelative(1.34f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _TireRepair!!
    }

@Suppress("ObjectPropertyName")
private var _TireRepair: ImageVector? = null
