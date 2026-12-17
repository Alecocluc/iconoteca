package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.HdrPlus: ImageVector
    get() {
        if (_HdrPlus != null) {
            return _HdrPlus!!
        }
        _HdrPlus = ImageVector.Builder(
            name = "HdrPlus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 14.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(6f, -7f)
                horizontalLineTo(16f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 13.5f)
                curveToRelative(0f, 0.6f, -0.4f, 1.1f, -0.9f, 1.4f)
                lineTo(12f, 19f)
                horizontalLineToRelative(-1.5f)
                lineToRelative(-0.9f, -2f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.8f, 0f, 1.5f, 0.7f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -3.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(12f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                horizontalLineTo(12f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(5.5f, 4f)
                horizontalLineTo(16f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(16f)
                horizontalLineTo(13f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(13f)
                horizontalLineTo(16f)
                verticalLineToRelative(1.49f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(16f)
                close()
                moveToRelative(0f, -5.5f)
                curveToRelative(0f, 0.8f, -0.7f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                curveToRelative(0.8f, 0f, 1.5f, 0.7f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _HdrPlus!!
    }

@Suppress("ObjectPropertyName")
private var _HdrPlus: ImageVector? = null
