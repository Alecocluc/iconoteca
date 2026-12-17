package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.HdrAutoSelect: ImageVector
    get() {
        if (_HdrAutoSelect != null) {
            return _HdrAutoSelect!!
        }
        _HdrAutoSelect = ImageVector.Builder(
            name = "HdrAutoSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 18f)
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
                moveToRelative(6.5f, -2f)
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
                moveToRelative(12f, -2f)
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
                moveTo(13f, 22f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.1f)
                lineToRelative(0.9f, 2f)
                horizontalLineTo(18f)
                lineToRelative(-0.86f, -2f)
                horizontalLineTo(18f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(1.5f, -4.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                close()
                moveTo(11.97f, 5.3f)
                lineToRelative(-1.02f, 2.89f)
                horizontalLineToRelative(2.1f)
                lineTo(12.03f, 5.3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(8.69f, 2f, 6f, 4.69f, 6f, 8f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                close()
                moveToRelative(2.04f, 9f)
                lineToRelative(-0.63f, -1.79f)
                horizontalLineToRelative(-2.83f)
                lineTo(9.96f, 11f)
                horizontalLineTo(8.74f)
                lineToRelative(2.63f, -7f)
                horizontalLineToRelative(1.25f)
                lineToRelative(2.63f, 7f)
                horizontalLineToRelative(-1.21f)
                close()
            }
        }.build()
        return _HdrAutoSelect!!
    }

@Suppress("ObjectPropertyName")
private var _HdrAutoSelect: ImageVector? = null
