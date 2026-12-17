package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Kayaking: ImageVector
    get() {
        if (_Kayaking != null) {
            return _Kayaking!!
        }
        _Kayaking = ImageVector.Builder(
            name = "Kayaking",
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
                moveTo(12f, 5.5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(12f, 12f)
                reflectiveCurveToRelative(-1.52f, 0.71f, -3.93f, 1.37f)
                curveToRelative(-0.82f, -0.23f, -1.53f, -0.75f, -2.07f, -1.37f)
                curveToRelative(-0.73f, 0.84f, -1.8f, 1.5f, -3f, 1.5f)
                reflectiveCurveToRelative(-2.27f, -0.66f, -3f, -1.5f)
                curveToRelative(-0.73f, 0.84f, -1.8f, 1.5f, -3f, 1.5f)
                reflectiveCurveToRelative(-2.27f, -0.66f, -3f, -1.5f)
                curveToRelative(-0.54f, 0.61f, -1.25f, 1.13f, -2.07f, 1.37f)
                curveTo(1.52f, 18.21f, 0f, 17.5f, 0f, 17.5f)
                reflectiveCurveToRelative(2.93f, -1.36f, 7.13f, -2.08f)
                lineToRelative(1.35f, -4.17f)
                curveToRelative(0.31f, -0.95f, 1.32f, -1.47f, 2.27f, -1.16f)
                curveToRelative(0.09f, 0.03f, 0.19f, 0.07f, 0.27f, 0.11f)
                lineToRelative(2.47f, 1.3f)
                lineToRelative(2.84f, -1.5f)
                lineToRelative(1.65f, -3.71f)
                lineToRelative(-0.51f, -1.32f)
                lineTo(18.8f, 2f)
                lineTo(22f, 3.43f)
                lineTo(20.67f, 6.4f)
                lineToRelative(-1.31f, 0.5f)
                lineToRelative(-3.72f, 8.34f)
                curveToRelative(4.85f, 0.63f, 8.36f, 2.26f, 8.36f, 2.26f)
                close()
                moveToRelative(-8.98f, -4.54f)
                lineToRelative(-1.52f, 0.8f)
                lineToRelative(-1.75f, -0.92f)
                lineToRelative(-0.71f, 2.17f)
                curveToRelative(0.32f, 0f, 0.64f, -0.01f, 0.96f, -0.01f)
                curveToRelative(0.71f, 0f, 1.4f, 0.03f, 2.07f, 0.08f)
                lineToRelative(0.95f, -2.12f)
                close()
            }
        }.build()
        return _Kayaking!!
    }

@Suppress("ObjectPropertyName")
private var _Kayaking: ImageVector? = null
