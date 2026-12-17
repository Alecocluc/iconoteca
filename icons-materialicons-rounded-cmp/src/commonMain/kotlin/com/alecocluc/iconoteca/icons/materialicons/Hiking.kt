package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Hiking: ImageVector
    get() {
        if (_Hiking != null) {
            return _Hiking!!
        }
        _Hiking = ImageVector.Builder(
            name = "Hiking",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 5.5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveTo(18.25f, 9f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                verticalLineToRelative(1.03f)
                curveToRelative(-1.23f, -0.37f, -2.22f, -1.17f, -2.8f, -2.18f)
                lineToRelative(-1f, -1.6f)
                curveToRelative(-0.41f, -0.65f, -1.11f, -1f, -1.84f, -1f)
                curveToRelative(-0.78f, 0f, -1.59f, 0.5f, -1.78f, 1.44f)
                lineTo(7.25f, 21.76f)
                curveToRelative(-0.13f, 0.64f, 0.36f, 1.24f, 1.02f, 1.24f)
                curveToRelative(0.49f, 0f, 0.91f, -0.34f, 1.02f, -0.81f)
                lineTo(10.9f, 15f)
                lineToRelative(2.1f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-5.64f)
                curveToRelative(0f, -0.55f, -0.22f, -1.07f, -0.62f, -1.45f)
                lineTo(12.9f, 13.5f)
                lineToRelative(0.6f, -3f)
                curveToRelative(1f, 1.15f, 2.41f, 2.01f, 4f, 2.34f)
                verticalLineToRelative(9.41f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(9.75f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                close()
                moveTo(7.43f, 13.13f)
                lineToRelative(-2.12f, -0.41f)
                arcToRelative(0.999f, 0.999f, 0f, false, true, -0.79f, -1.17f)
                lineToRelative(0.76f, -3.93f)
                arcToRelative(2f, 2f, 0f, false, true, 2.34f, -1.58f)
                lineToRelative(1.16f, 0.23f)
                lineToRelative(-1.35f, 6.86f)
                close()
            }
        }.build()
        return _Hiking!!
    }

@Suppress("ObjectPropertyName")
private var _Hiking: ImageVector? = null
