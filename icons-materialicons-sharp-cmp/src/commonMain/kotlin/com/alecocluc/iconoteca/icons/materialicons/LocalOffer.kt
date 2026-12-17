package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LocalOffer: ImageVector
    get() {
        if (_LocalOffer != null) {
            return _LocalOffer!!
        }
        _LocalOffer = ImageVector.Builder(
            name = "LocalOffer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.83f, 12.99f)
                lineTo(11.83f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(9.83f)
                lineToRelative(10.99f, 10.99f)
                lineToRelative(9.84f, -9.83f)
                close()
                moveTo(5.5f, 7f)
                curveTo(4.67f, 7f, 4f, 6.33f, 4f, 5.5f)
                reflectiveCurveTo(4.67f, 4f, 5.5f, 4f)
                reflectiveCurveTo(7f, 4.67f, 7f, 5.5f)
                reflectiveCurveTo(6.33f, 7f, 5.5f, 7f)
                close()
            }
        }.build()
        return _LocalOffer!!
    }

@Suppress("ObjectPropertyName")
private var _LocalOffer: ImageVector? = null
