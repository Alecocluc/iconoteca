package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SmartScreen: ImageVector
    get() {
        if (_SmartScreen != null) {
            return _SmartScreen!!
        }
        _SmartScreen = ImageVector.Builder(
            name = "SmartScreen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 17f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(10f)
                close()
                moveTo(20f, 7f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 11.25f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(2.5f, 0f)
                horizontalLineTo(15f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(-5f, 0f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(-2.5f, 0f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(21f, 5f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(4f, 17f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(14f, 0f)
                horizontalLineTo(6f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(3f, 0f)
                horizontalLineToRelative(-1f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _SmartScreen!!
    }

@Suppress("ObjectPropertyName")
private var _SmartScreen: ImageVector? = null
