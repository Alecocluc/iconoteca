package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SmartScreen: ImageVector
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
            ) {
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
                moveToRelative(-3f, 12f)
                horizontalLineTo(6f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(10f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 11.25f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(15f)
                close()
                moveToRelative(-2.5f, 0f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(-2.5f, 0f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(10f)
                close()
                moveToRelative(-2.5f, 0f)
                horizontalLineTo(9f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(7.5f)
                close()
            }
        }.build()
        return _SmartScreen!!
    }

@Suppress("ObjectPropertyName")
private var _SmartScreen: ImageVector? = null
