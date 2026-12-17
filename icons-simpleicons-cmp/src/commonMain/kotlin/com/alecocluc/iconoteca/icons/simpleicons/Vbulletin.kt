package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vbulletin: ImageVector
    get() {
        if (_Vbulletin != null) {
            return _Vbulletin!!
        }
        _Vbulletin = ImageVector.Builder(
            name = "Vbulletin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.09f, 10.316f)
                verticalLineTo(24f)
                horizontalLineToRelative(21.82f)
                verticalLineTo(0f)
                horizontalLineToRelative(-2.417f)
                lineToRelative(-5.461f, 19.613f)
                horizontalLineToRelative(-6.09f)
                lineToRelative(-3.134f, -9.246f)
                close()
                moveToRelative(9.283f, -4.444f)
                lineToRelative(1.363f, 6.308f)
                lineTo(13.955f, 0f)
                horizontalLineTo(1.089f)
                verticalLineToRelative(5.872f)
                close()
            }
        }.build()
        return _Vbulletin!!
    }

@Suppress("ObjectPropertyName")
private var _Vbulletin: ImageVector? = null
