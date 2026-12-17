package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NorthWest: ImageVector
    get() {
        if (_NorthWest != null) {
            return _NorthWest!!
        }
        _NorthWest = ImageVector.Builder(
            name = "NorthWest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 15f)
                horizontalLineToRelative(2f)
                verticalLineTo(8.41f)
                lineTo(18.59f, 20f)
                lineTo(20f, 18.59f)
                lineTo(8.41f, 7f)
                horizontalLineTo(15f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _NorthWest!!
    }

@Suppress("ObjectPropertyName")
private var _NorthWest: ImageVector? = null
