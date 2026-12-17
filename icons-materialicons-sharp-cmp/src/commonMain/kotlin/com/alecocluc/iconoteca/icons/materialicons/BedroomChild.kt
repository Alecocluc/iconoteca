package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BedroomChild: ImageVector
    get() {
        if (_BedroomChild != null) {
            return _BedroomChild!!
        }
        _BedroomChild = ImageVector.Builder(
            name = "BedroomChild",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 8.5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                close()
                moveTo(7.51f, 12f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                verticalLineTo(2f)
                close()
                moveToRelative(-4f, 15f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-9f)
                verticalLineTo(17f)
                horizontalLineTo(6f)
                verticalLineToRelative(-6.32f)
                lineToRelative(1.5f, -0.01f)
                verticalLineTo(7f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(3.67f)
                horizontalLineTo(18f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return _BedroomChild!!
    }

@Suppress("ObjectPropertyName")
private var _BedroomChild: ImageVector? = null
