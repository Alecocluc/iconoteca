package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Badge: ImageVector
    get() {
        if (_Badge != null) {
            return _Badge!!
        }
        _Badge = ImageVector.Builder(
            name = "Badge",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 13.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(12f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(4f)
                verticalLineTo(15f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(20f, 7f)
                horizontalLineToRelative(-5f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-9f, -3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveToRelative(9f, 16f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(11f)
                close()
                moveTo(9f, 15f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                reflectiveCurveTo(9.83f, 12f, 9f, 12f)
                reflectiveCurveToRelative(-1.5f, 0.67f, -1.5f, 1.5f)
                reflectiveCurveTo(8.17f, 15f, 9f, 15f)
                close()
                moveToRelative(2.08f, 1.18f)
                curveToRelative(-0.64f, -0.28f, -1.34f, -0.43f, -2.08f, -0.43f)
                reflectiveCurveToRelative(-1.44f, 0.15f, -2.08f, 0.43f)
                curveToRelative(-0.56f, 0.24f, -0.92f, 0.78f, -0.92f, 1.39f)
                verticalLineTo(18f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-0.43f)
                curveToRelative(0f, -0.61f, -0.36f, -1.15f, -0.92f, -1.39f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13f, 11f)
                horizontalLineToRelative(-2f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                horizontalLineTo(4f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(16f)
                verticalLineTo(9f)
                horizontalLineToRelative(-5f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                close()
                moveToRelative(-4f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(9.83f, 15f, 9f, 15f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(8.17f, 12f, 9f, 12f)
                close()
                moveToRelative(3f, 6f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.43f)
                curveToRelative(0f, -0.6f, 0.36f, -1.15f, 0.92f, -1.39f)
                curveToRelative(0.64f, -0.28f, 1.34f, -0.43f, 2.08f, -0.43f)
                reflectiveCurveToRelative(1.44f, 0.15f, 2.08f, 0.43f)
                curveToRelative(0.55f, 0.24f, 0.92f, 0.78f, 0.92f, 1.39f)
                verticalLineTo(18f)
                close()
                moveToRelative(6f, -1.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(15f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineToRelative(-4f)
                verticalLineTo(12f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _Badge!!
    }

@Suppress("ObjectPropertyName")
private var _Badge: ImageVector? = null
