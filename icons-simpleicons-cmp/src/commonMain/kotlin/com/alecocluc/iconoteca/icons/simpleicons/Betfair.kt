package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Betfair: ImageVector
    get() {
        if (_Betfair != null) {
            return _Betfair!!
        }
        _Betfair = ImageVector.Builder(
            name = "Betfair",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.218f, 3.14f)
                horizontalLineToRelative(-7.083f)
                verticalLineToRelative(3.6f)
                horizontalLineTo(9.352f)
                lineToRelative(7.359f, 8.582f)
                lineTo(24f, 6.67f)
                horizontalLineToRelative(-3.782f)
                close()
                moveTo(0f, 17.26f)
                horizontalLineToRelative(3.782f)
                verticalLineToRelative(3.6f)
                horizontalLineToRelative(7.083f)
                verticalLineToRelative(-3.6f)
                horizontalLineToRelative(3.783f)
                lineToRelative(-7.29f, -8.583f)
                close()
            }
        }.build()
        return _Betfair!!
    }

@Suppress("ObjectPropertyName")
private var _Betfair: ImageVector? = null
