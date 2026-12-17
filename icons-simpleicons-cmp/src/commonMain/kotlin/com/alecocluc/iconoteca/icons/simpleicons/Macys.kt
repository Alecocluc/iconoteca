package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Macys: ImageVector
    get() {
        if (_Macys != null) {
            return _Macys!!
        }
        _Macys = ImageVector.Builder(
            name = "Macys",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.015f, 0.624f)
                lineTo(9.19f, 9.293f)
                horizontalLineTo(0f)
                lineToRelative(7.445f, 5.384f)
                lineToRelative(-2.819f, 8.673f)
                lineTo(12f, 17.986f)
                lineToRelative(7.422f, 5.393f)
                lineToRelative(-2.835f, -8.713f)
                lineTo(24f, 9.292f)
                horizontalLineToRelative(-9.162f)
                lineTo(12.015f, 0.622f)
                verticalLineToRelative(0.002f)
                close()
            }
        }.build()
        return _Macys!!
    }

@Suppress("ObjectPropertyName")
private var _Macys: ImageVector? = null
