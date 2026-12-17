package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FitScreen: ImageVector
    get() {
        if (_FitScreen != null) {
            return _FitScreen!!
        }
        _FitScreen = ImageVector.Builder(
            name = "FitScreen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 10f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 16f)
                horizontalLineToRelative(12f)
                verticalLineTo(8f)
                horizontalLineTo(6f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(2f, -6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(-4f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(0f, -9f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                close()
                moveToRelative(16f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _FitScreen!!
    }

@Suppress("ObjectPropertyName")
private var _FitScreen: ImageVector? = null
