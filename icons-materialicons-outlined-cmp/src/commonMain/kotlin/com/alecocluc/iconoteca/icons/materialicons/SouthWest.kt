package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SouthWest: ImageVector
    get() {
        if (_SouthWest != null) {
            return _SouthWest!!
        }
        _SouthWest = ImageVector.Builder(
            name = "SouthWest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 19f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8.41f)
                lineTo(20f, 5.41f)
                lineTo(18.59f, 4f)
                lineTo(7f, 15.59f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _SouthWest!!
    }

@Suppress("ObjectPropertyName")
private var _SouthWest: ImageVector? = null
