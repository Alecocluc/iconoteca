package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NoDrinks: ImageVector
    get() {
        if (_NoDrinks != null) {
            return _NoDrinks!!
        }
        _NoDrinks = ImageVector.Builder(
            name = "NoDrinks",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.83f, 3f)
                horizontalLineTo(21f)
                verticalLineToRelative(2f)
                lineToRelative(-6.2f, 6.97f)
                lineTo(9.83f, 7f)
                horizontalLineToRelative(6.74f)
                lineToRelative(1.78f, -2f)
                horizontalLineTo(7.83f)
                lineToRelative(-2f, -2f)
                close()
                moveToRelative(13.95f, 19.61f)
                lineTo(18f, 20.83f)
                verticalLineTo(21f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                lineToRelative(-1.37f, -1.54f)
                lineToRelative(-8.24f, -8.24f)
                lineTo(2.8f, 2.81f)
                lineTo(3f, 3f)
                lineToRelative(18.19f, 18.19f)
                lineToRelative(-1.41f, 1.42f)
                close()
                moveTo(16.17f, 19f)
                lineTo(13f, 15.83f)
                verticalLineTo(19f)
                horizontalLineToRelative(3.17f)
                close()
            }
        }.build()
        return _NoDrinks!!
    }

@Suppress("ObjectPropertyName")
private var _NoDrinks: ImageVector? = null
