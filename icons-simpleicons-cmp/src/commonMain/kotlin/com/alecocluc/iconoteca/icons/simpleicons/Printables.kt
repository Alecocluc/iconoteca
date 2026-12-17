package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Printables: ImageVector
    get() {
        if (_Printables != null) {
            return _Printables!!
        }
        _Printables = ImageVector.Builder(
            name = "Printables",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.678f, 4.8f)
                lineTo(12f, 9.6f)
                verticalLineToRelative(9.6f)
                lineToRelative(8.322f, -4.8f)
                verticalLineTo(4.8f)
                lineTo(12f, 0f)
                close()
                moveTo(12f, 19.2f)
                lineToRelative(-8.322f, -4.8f)
                verticalLineTo(24f)
                close()
            }
        }.build()
        return _Printables!!
    }

@Suppress("ObjectPropertyName")
private var _Printables: ImageVector? = null
