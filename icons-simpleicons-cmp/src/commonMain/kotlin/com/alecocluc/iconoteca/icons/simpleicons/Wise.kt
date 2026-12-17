package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wise: ImageVector
    get() {
        if (_Wise != null) {
            return _Wise!!
        }
        _Wise = ImageVector.Builder(
            name = "Wise",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.488f, 7.469f)
                lineTo(0f, 15.05f)
                horizontalLineToRelative(11.585f)
                lineToRelative(1.301f, -3.576f)
                horizontalLineTo(7.922f)
                lineToRelative(3.033f, -3.507f)
                lineToRelative(0.01f, -0.092f)
                lineTo(8.993f, 4.48f)
                horizontalLineToRelative(8.873f)
                lineToRelative(-6.878f, 18.925f)
                horizontalLineToRelative(4.706f)
                lineTo(24f, 0.595f)
                horizontalLineTo(2.543f)
                lineToRelative(3.945f, 6.874f)
                close()
            }
        }.build()
        return _Wise!!
    }

@Suppress("ObjectPropertyName")
private var _Wise: ImageVector? = null
