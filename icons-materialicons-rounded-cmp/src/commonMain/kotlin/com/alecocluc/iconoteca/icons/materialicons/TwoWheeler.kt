package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TwoWheeler: ImageVector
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
                moveTo(20f, 11f)
                curveToRelative(-0.18f, 0f, -0.36f, 0.03f, -0.53f, 0.05f)
                lineTo(17.41f, 9f)
                horizontalLineTo(19f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-0.38f)
                curveToRelative(0f, -0.74f, -0.78f, -1.23f, -1.45f, -0.89f)
                lineToRelative(-2.28f, 1.14f)
                lineTo(13.7f, 5.3f)
                arcTo(0.976f, 0.976f, 0f, false, false, 13f, 5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2.17f)
                curveToRelative(0.27f, 0f, 0.52f, 0.11f, 0.71f, 0.29f)
                lineTo(14.59f, 9f)
                horizontalLineToRelative(-3.35f)
                curveToRelative(-0.16f, 0f, -0.31f, 0.04f, -0.45f, 0.11f)
                lineToRelative(-3.14f, 1.57f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, -1.15f, -0.19f)
                lineToRelative(-1.2f, -1.2f)
                curveTo(5.11f, 9.11f, 4.85f, 9f, 4.59f, 9f)
                horizontalLineTo(1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(4f, 4f, 0f, false, false, -3.89f, 4.94f)
                arcToRelative(3.96f, 3.96f, 0f, false, false, 2.95f, 2.95f)
                arcTo(4f, 4f, 0f, false, false, 8f, 15f)
                lineToRelative(1.41f, 1.41f)
                curveToRelative(0.38f, 0.38f, 0.89f, 0.59f, 1.42f, 0.59f)
                horizontalLineToRelative(1.01f)
                curveToRelative(0.72f, 0f, 1.38f, -0.38f, 1.74f, -1.01f)
                lineToRelative(2.91f, -5.09f)
                lineToRelative(1.01f, 1.01f)
                arcToRelative(3.974f, 3.974f, 0f, false, false, -1.38f, 4.05f)
                curveToRelative(0.34f, 1.44f, 1.51f, 2.61f, 2.95f, 2.94f)
                arcTo(4.01f, 4.01f, 0f, false, false, 24f, 15f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                close()
                moveTo(4f, 17f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
                moveToRelative(16f, 0f)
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
