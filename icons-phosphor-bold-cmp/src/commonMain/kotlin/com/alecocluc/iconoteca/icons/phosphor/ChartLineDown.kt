package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartLineDown: ImageVector
    get() {
        if (_ChartLineDown != null) {
            return _ChartLineDown!!
        }
        _ChartLineDown = ImageVector.Builder(
            name = "ChartLineDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(59f)
                lineToRelative(52f, 52f)
                lineToRelative(23.51f, -23.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineTo(188f, 139f)
                verticalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(40f)
                quadToRelative(0f, 0.6f, -0.06f, 1.2f)
                curveToRelative(0f, 0.16f, -0.05f, 0.33f, -0.07f, 0.49f)
                reflectiveCurveToRelative(-0.06f, 0.45f, -0.1f, 0.67f)
                reflectiveCurveToRelative(-0.09f, 0.38f, -0.14f, 0.56f)
                reflectiveCurveToRelative(-0.09f, 0.39f, -0.15f, 0.58f)
                lineToRelative(-0.19f, 0.54f)
                curveToRelative(-0.07f, 0.19f, -0.13f, 0.38f, -0.21f, 0.56f)
                reflectiveCurveToRelative(-0.15f, 0.34f, -0.23f, 0.5f)
                reflectiveCurveToRelative(-0.17f, 0.38f, -0.27f, 0.57f)
                reflectiveCurveToRelative(-0.18f, 0.3f, -0.27f, 0.45f)
                reflectiveCurveToRelative(-0.21f, 0.38f, -0.33f, 0.56f)
                reflectiveCurveToRelative(-0.24f, 0.32f, -0.36f, 0.47f)
                reflectiveCurveToRelative(-0.22f, 0.32f, -0.34f, 0.47f)
                reflectiveCurveToRelative(-0.46f, 0.53f, -0.71f, 0.78f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-0.1f, 0.08f)
                curveToRelative(-0.25f, 0.25f, -0.51f, 0.48f, -0.78f, 0.71f)
                lineToRelative(-0.46f, 0.34f)
                curveToRelative(-0.16f, 0.12f, -0.32f, 0.25f, -0.48f, 0.36f)
                reflectiveCurveToRelative(-0.37f, 0.22f, -0.55f, 0.33f)
                reflectiveCurveToRelative(-0.3f, 0.19f, -0.46f, 0.27f)
                reflectiveCurveToRelative(-0.37f, 0.18f, -0.56f, 0.27f)
                reflectiveCurveToRelative(-0.33f, 0.16f, -0.51f, 0.23f)
                lineToRelative(-0.54f, 0.21f)
                lineToRelative(-0.57f, 0.19f)
                arcToRelative(4.92f, 4.92f, 0f, false, true, -0.55f, 0.14f)
                lineToRelative(-0.58f, 0.15f)
                lineToRelative(-0.64f, 0.09f)
                lineToRelative(-0.53f, 0.08f)
                arcTo(11.51f, 11.51f, 0f, false, true, 200f, 180f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(11f)
                lineToRelative(-43f, -43f)
                lineToRelative(-23.51f, 23.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(44f, 93f)
                verticalLineTo(196f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 208f)
                close()
            }
        }.build()
        return _ChartLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ChartLineDown: ImageVector? = null
