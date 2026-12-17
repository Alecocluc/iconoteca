package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoFood: ImageVector
    get() {
        if (_NoFood != null) {
            return _NoFood!!
        }
        _NoFood = ImageVector.Builder(
            name = "NoFood",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.35f, 8.52f)
                lineTo(11f, 5f)
                horizontalLineToRelative(5f)
                verticalLineTo(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5f)
                lineToRelative(-1.38f, 13.79f)
                lineTo(18f, 15.17f)
                lineToRelative(-6.65f, -6.65f)
                close()
                moveTo(21.9f, 21.9f)
                lineTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                lineToRelative(5.7f, 5.7f)
                curveTo(3.46f, 9.83f, 1f, 11.76f, 1f, 15f)
                horizontalLineToRelative(11.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.17f)
                lineToRelative(4.49f, 4.49f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(1f, 23f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-2f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _NoFood!!
    }

@Suppress("ObjectPropertyName")
private var _NoFood: ImageVector? = null
