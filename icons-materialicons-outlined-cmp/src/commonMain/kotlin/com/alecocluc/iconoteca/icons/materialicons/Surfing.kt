package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Surfing: ImageVector
    get() {
        if (_Surfing != null) {
            return _Surfing!!
        }
        _Surfing = ImageVector.Builder(
            name = "Surfing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 23f)
                curveToRelative(-1.03f, 0f, -2.06f, -0.25f, -3f, -0.75f)
                curveToRelative(-1.89f, 1f, -4.11f, 1f, -6f, 0f)
                curveToRelative(-1.89f, 1f, -4.11f, 1f, -6f, 0f)
                curveToRelative(-0.95f, 0.5f, -1.97f, 0.75f, -3f, 0.75f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1f)
                curveToRelative(1.04f, 0f, 2.08f, -0.35f, 3f, -1f)
                curveToRelative(1.83f, 1.3f, 4.17f, 1.3f, 6f, 0f)
                curveToRelative(1.83f, 1.3f, 4.17f, 1.3f, 6f, 0f)
                curveToRelative(0.91f, 0.65f, 1.96f, 1f, 3f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(17f, 1.5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2.57f, 6.98f)
                lineTo(12.18f, 10f)
                lineTo(16f, 13f)
                verticalLineToRelative(3.84f)
                curveToRelative(0.53f, 0.38f, 1.03f, 0.78f, 1.49f, 1.17f)
                curveToRelative(-0.68f, 0.58f, -1.55f, 0.99f, -2.49f, 0.99f)
                curveToRelative(-1.2f, 0f, -2.27f, -0.66f, -3f, -1.5f)
                curveToRelative(-0.73f, 0.84f, -1.8f, 1.5f, -3f, 1.5f)
                curveToRelative(-0.33f, 0f, -0.65f, -0.05f, -0.96f, -0.14f)
                curveTo(5.19f, 16.9f, 3f, 14.72f, 3f, 13.28f)
                curveTo(3f, 12.25f, 4.01f, 12f, 4.85f, 12f)
                curveToRelative(0.98f, 0f, 2.28f, 0.31f, 3.7f, 0.83f)
                lineToRelative(-0.53f, -3.1f)
                curveToRelative(-0.11f, -0.67f, 0.18f, -1.38f, 0.78f, -1.79f)
                lineToRelative(2.15f, -1.45f)
                lineToRelative(-2f, -0.37f)
                lineToRelative(-2.82f, 1.93f)
                lineTo(5f, 6.4f)
                lineTo(8.5f, 4f)
                lineToRelative(5.55f, 1.03f)
                curveToRelative(0.45f, 0.09f, 0.93f, 0.37f, 1.22f, 0.89f)
                lineToRelative(0.88f, 1.55f)
                arcTo(5.007f, 5.007f, 0f, false, false, 20.5f, 10f)
                verticalLineToRelative(2f)
                arcToRelative(7.01f, 7.01f, 0f, false, true, -6.07f, -3.52f)
                close()
                moveTo(10.3f, 11.1f)
                lineToRelative(0.44f, 2.65f)
                curveToRelative(0.92f, 0.42f, 2.48f, 1.27f, 3.26f, 1.75f)
                verticalLineTo(14f)
                lineToRelative(-3.7f, -2.9f)
                close()
            }
        }.build()
        return _Surfing!!
    }

@Suppress("ObjectPropertyName")
private var _Surfing: ImageVector? = null
