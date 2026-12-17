package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Person4: ImageVector
    get() {
        if (_Person4 != null) {
            return _Person4!!
        }
        _Person4 = ImageVector.Builder(
            name = "Person4",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(-4f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(5.48f, 6.34f)
                curveTo(16.29f, 15.73f, 14.37f, 15f, 12f, 15f)
                curveToRelative(-2.37f, 0f, -4.29f, 0.73f, -5.48f, 1.34f)
                curveToRelative(-0.32f, 0.16f, -0.52f, 0.5f, -0.52f, 0.88f)
                verticalLineTo(18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -0.38f, -0.2f, -0.72f, -0.52f, -0.88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.39f, 14.56f)
                curveTo(16.71f, 13.7f, 14.53f, 13f, 12f, 13f)
                reflectiveCurveToRelative(-4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 4f, 17.22f)
                verticalLineTo(20f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
                moveTo(18f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -0.38f, 0.2f, -0.72f, 0.52f, -0.88f)
                curveTo(7.71f, 15.73f, 9.63f, 15f, 12f, 15f)
                curveToRelative(2.37f, 0f, 4.29f, 0.73f, 5.48f, 1.34f)
                curveToRelative(0.32f, 0.16f, 0.52f, 0.5f, 0.52f, 0.88f)
                verticalLineTo(18f)
                close()
                moveToRelative(-6f, -6f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                curveToRelative(-0.52f, 0f, -0.98f, 0.27f, -1.25f, 0.67f)
                curveToRelative(-0.27f, -0.4f, -0.73f, -0.67f, -1.25f, -0.67f)
                reflectiveCurveToRelative(-0.98f, 0.27f, -1.25f, 0.67f)
                curveToRelative(-0.27f, -0.4f, -0.73f, -0.67f, -1.25f, -0.67f)
                curveTo(8.67f, 3f, 8f, 3.67f, 8f, 4.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                close()
                moveToRelative(-2f, -6.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _Person4!!
    }

@Suppress("ObjectPropertyName")
private var _Person4: ImageVector? = null
