package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.West: ImageVector
    get() {
        if (_West != null) {
            return _West!!
        }
        _West = ImageVector.Builder(
            name = "West",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 19f)
                lineToRelative(1.41f, -1.41f)
                lineTo(5.83f, 13f)
                horizontalLineTo(22f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5.83f)
                lineToRelative(4.59f, -4.59f)
                lineTo(9f, 5f)
                lineToRelative(-7f, 7f)
                lineToRelative(7f, 7f)
                close()
            }
        }.build()
        return _West!!
    }

@Suppress("ObjectPropertyName")
private var _West: ImageVector? = null
