package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TwoWheeler: ImageVector
    get() {
        if (_TwoWheeler != null) {
            return _TwoWheeler!!
        }
        _TwoWheeler = ImageVector.Builder(
            name = "TwoWheeler",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.17f, 11f)
                horizontalLineTo(4f)
                horizontalLineToRelative(0.17f)
                moveToRelative(9.24f, -6f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.59f)
                lineToRelative(2f, 2f)
                horizontalLineTo(11f)
                lineToRelative(-4f, 2f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                lineToRelative(2f, 2f)
                horizontalLineToRelative(3f)
                lineToRelative(3.49f, -6.1f)
                lineToRelative(1.01f, 1.01f)
                curveToRelative(-0.91f, 0.73f, -1.5f, 1.84f, -1.5f, 3.09f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                curveToRelative(-0.18f, 0f, -0.36f, 0.03f, -0.53f, 0.05f)
                lineTo(17.41f, 9f)
                horizontalLineTo(20f)
                verticalLineTo(6f)
                lineToRelative(-3.72f, 1.86f)
                lineTo(13.41f, 5f)
                close()
                moveTo(20f, 17f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
                moveTo(4f, 17f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _TwoWheeler!!
    }

@Suppress("ObjectPropertyName")
private var _TwoWheeler: ImageVector? = null
