package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.HdrEnhancedSelect: ImageVector
    get() {
        if (_HdrEnhancedSelect != null) {
            return _HdrEnhancedSelect!!
        }
        _HdrEnhancedSelect = ImageVector.Builder(
            name = "HdrEnhancedSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(8.69f, 2f, 6f, 4.69f, 6f, 8f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                close()
                moveToRelative(3f, 7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-5f, 7f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(10f)
                curveToRelative(0.8f, 0f, 1.5f, -0.7f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.8f, -0.7f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(0f, 4.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(8f, -4.5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.1f)
                lineToRelative(0.9f, 2f)
                horizontalLineTo(18f)
                lineToRelative(-0.86f, -2f)
                horizontalLineTo(18f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(-1.5f, 2.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-13f, -0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(22f)
                horizontalLineTo(5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(3.5f)
                close()
                moveToRelative(18.5f, 0.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(20f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(22f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _HdrEnhancedSelect!!
    }

@Suppress("ObjectPropertyName")
private var _HdrEnhancedSelect: ImageVector? = null
