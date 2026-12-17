package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Mosque: ImageVector
    get() {
        if (_Mosque != null) {
            return _Mosque!!
        }
        _Mosque = ImageVector.Builder(
            name = "Mosque",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 8f)
                horizontalLineToRelative(10f)
                curveToRelative(0.29f, 0f, 0.57f, 0.06f, 0.84f, 0.13f)
                curveToRelative(0.09f, -0.33f, 0.16f, -0.67f, 0.16f, -1.04f)
                curveToRelative(0f, -1.31f, -0.65f, -2.53f, -1.74f, -3.25f)
                lineTo(12f, 1f)
                lineTo(7.74f, 3.84f)
                arcTo(3.887f, 3.887f, 0f, false, false, 6f, 7.09f)
                curveToRelative(0f, 0.37f, 0.07f, 0.71f, 0.16f, 1.04f)
                curveToRelative(0.27f, -0.07f, 0.55f, -0.13f, 0.84f, -0.13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 7f)
                curveToRelative(0f, -1.1f, -2f, -3f, -2f, -3f)
                reflectiveCurveToRelative(-2f, 1.9f, -2f, 3f)
                curveToRelative(0f, 0.74f, 0.4f, 1.38f, 1f, 1.72f)
                verticalLineTo(13f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineTo(8.72f)
                curveToRelative(0.6f, -0.34f, 1f, -0.98f, 1f, -1.72f)
                curveToRelative(0f, -1.1f, -2f, -3f, -2f, -3f)
                reflectiveCurveTo(0f, 5.9f, 0f, 7f)
                curveToRelative(0f, 0.74f, 0.4f, 1.38f, 1f, 1.72f)
                verticalLineTo(21f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(9f)
                verticalLineTo(8.72f)
                curveToRelative(0.6f, -0.34f, 1f, -0.98f, 1f, -1.72f)
                close()
            }
        }.build()
        return _Mosque!!
    }

@Suppress("ObjectPropertyName")
private var _Mosque: ImageVector? = null
