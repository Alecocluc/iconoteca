package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Actigraph: ImageVector
    get() {
        if (_Actigraph != null) {
            return _Actigraph!!
        }
        _Actigraph = ImageVector.Builder(
            name = "Actigraph",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.18899f, 0f)
                lineTo(0.8597f, 24f)
                horizontalLineToRelative(4.15078f)
                lineTo(12f, 4.97502f)
                horizontalLineToRelative(0.0304f)
                lineTo(18.9587f, 24f)
                horizontalLineToRelative(4.1816f)
                lineTo(14.18736f, 0.91564f)
                curveTo(13.97372f, 0.36626f, 13.44452f, 0f, 12.85444f, 0f)
                close()
                moveTo(12f, 13.71434f)
                arcToRelative(2.47223f, 2.47223f, 0f, false, false, -2.4723f, 2.47211f)
                arcTo(2.47223f, 2.47223f, 0f, false, false, 12f, 18.65876f)
                arcToRelative(2.47223f, 2.47223f, 0f, false, false, 2.47211f, -2.4723f)
                arcToRelative(2.47223f, 2.47223f, 0f, false, false, -2.4721f, -2.47212f)
                close()
            }
        }.build()
        return _Actigraph!!
    }

@Suppress("ObjectPropertyName")
private var _Actigraph: ImageVector? = null
