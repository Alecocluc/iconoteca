package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SouthEast: ImageVector
    get() {
        if (_SouthEast != null) {
            return _SouthEast!!
        }
        _SouthEast = ImageVector.Builder(
            name = "SouthEast",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 9f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6.59f)
                lineTo(5.41f, 4f)
                lineTo(4f, 5.41f)
                lineTo(15.59f, 17f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(10f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _SouthEast!!
    }

@Suppress("ObjectPropertyName")
private var _SouthEast: ImageVector? = null
