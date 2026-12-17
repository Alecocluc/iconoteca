package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.VapeFree: ImageVector
    get() {
        if (_VapeFree != null) {
            return _VapeFree!!
        }
        _VapeFree = ImageVector.Builder(
            name = "VapeFree",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 17.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16.5f)
                horizontalLineToRelative(1f)
                curveToRelative(1.33f, 0f, 2.71f, -0.18f, 4f, -0.5f)
                verticalLineToRelative(3f)
                curveToRelative(-1.29f, -0.32f, -2.67f, -0.5f, -4f, -0.5f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                close()
                moveTo(16.17f, 19f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(5.17f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-3.6f, -3.6f)
                close()
                moveToRelative(2.66f, -3f)
                horizontalLineTo(22f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.17f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(11f, 17.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f)
                close()
                moveToRelative(11f, -4.74f)
                verticalLineTo(15f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-2.23f)
                curveToRelative(0f, -2.24f, -1.76f, -4.07f, -4f, -4.07f)
                verticalLineTo(7.2f)
                curveToRelative(1.02f, 0f, 1.85f, -0.83f, 1.85f, -1.85f)
                reflectiveCurveTo(17.52f, 3.5f, 16.5f, 3.5f)
                verticalLineTo(2f)
                curveToRelative(1.85f, 0f, 3.35f, 1.5f, 3.35f, 3.35f)
                curveToRelative(0f, 0.93f, -0.38f, 1.77f, -1f, 2.38f)
                curveToRelative(1.87f, 0.89f, 3.15f, 2.81f, 3.15f, 5.03f)
                close()
                moveTo(11.15f, 8.32f)
                verticalLineTo(8.3f)
                curveToRelative(0f, -1.85f, 1.5f, -3.35f, 3.35f, -3.35f)
                verticalLineToRelative(1.5f)
                curveToRelative(-1.02f, 0f, -1.85f, 0.73f, -1.85f, 1.75f)
                reflectiveCurveToRelative(0.83f, 2f, 1.85f, 2f)
                horizontalLineToRelative(1.53f)
                curveToRelative(1.87f, 0f, 3.47f, 1.35f, 3.47f, 3.16f)
                verticalLineTo(15f)
                horizontalLineTo(18f)
                verticalLineToRelative(-1.3f)
                curveToRelative(0f, -1.31f, -0.92f, -2.05f, -1.97f, -2.05f)
                horizontalLineToRelative(-1.55f)
                lineToRelative(-3.33f, -3.33f)
                close()
            }
        }.build()
        return _VapeFree!!
    }

@Suppress("ObjectPropertyName")
private var _VapeFree: ImageVector? = null
