package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AddToHomeScreen: ImageVector
    get() {
        if (_AddToHomeScreen != null) {
            return _AddToHomeScreen!!
        }
        _AddToHomeScreen = ImageVector.Builder(
            name = "AddToHomeScreen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 1.01f)
                lineTo(8f, 1f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(14f)
                horizontalLineTo(8f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -1.99f, -2f, -1.99f)
                close()
                moveTo(10f, 15f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.59f)
                lineTo(3f, 15.59f)
                lineTo(4.41f, 17f)
                lineTo(10f, 11.41f)
                verticalLineTo(15f)
                close()
            }
        }.build()
        return _AddToHomeScreen!!
    }

@Suppress("ObjectPropertyName")
private var _AddToHomeScreen: ImageVector? = null
