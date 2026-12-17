package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SelfImprovement: ImageVector
    get() {
        if (_SelfImprovement != null) {
            return _SelfImprovement!!
        }
        _SelfImprovement = ImageVector.Builder(
            name = "SelfImprovement",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 16f)
                verticalLineToRelative(-2f)
                curveToRelative(-2.24f, 0f, -4.16f, -0.96f, -5.6f, -2.68f)
                lineToRelative(-1.34f, -1.6f)
                arcTo(1.98f, 1.98f, 0f, false, false, 12.53f, 9f)
                horizontalLineToRelative(-1.05f)
                curveToRelative(-0.59f, 0f, -1.15f, 0.26f, -1.53f, 0.72f)
                lineToRelative(-1.34f, 1.6f)
                curveTo(7.16f, 13.04f, 5.24f, 14f, 3f, 14f)
                verticalLineToRelative(2f)
                curveToRelative(2.77f, 0f, 5.19f, -1.17f, 7f, -3.25f)
                verticalLineTo(15f)
                lineToRelative(-3.88f, 1.55f)
                curveToRelative(-0.67f, 0.27f, -1.12f, 0.93f, -1.12f, 1.66f)
                curveTo(5f, 19.2f, 5.8f, 20f, 6.79f, 20f)
                horizontalLineTo(9f)
                verticalLineToRelative(-0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                reflectiveCurveToRelative(-0.22f, 0.5f, -0.5f, 0.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(7.21f)
                curveToRelative(0.99f, 0f, 1.79f, -0.8f, 1.79f, -1.79f)
                curveToRelative(0f, -0.73f, -0.45f, -1.39f, -1.12f, -1.66f)
                lineTo(14f, 15f)
                verticalLineToRelative(-2.25f)
                curveToRelative(1.81f, 2.08f, 4.23f, 3.25f, 7f, 3.25f)
                close()
            }
        }.build()
        return _SelfImprovement!!
    }

@Suppress("ObjectPropertyName")
private var _SelfImprovement: ImageVector? = null
