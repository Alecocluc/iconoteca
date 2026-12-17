package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Thefinals: ImageVector
    get() {
        if (_Thefinals != null) {
            return _Thefinals!!
        }
        _Thefinals = ImageVector.Builder(
            name = "Thefinals",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.523f, 19.319f)
                horizontalLineTo(24f)
                lineTo(14.965f, 6.295f)
                curveToRelative(-0.626f, -0.904f, -1.51f, -1.614f, -2.847f, -1.614f)
                curveToRelative(-1.38f, 0f, -2.264f, 0.775f, -2.889f, 1.614f)
                lineTo(0f, 19.319f)
                horizontalLineToRelative(5.261f)
                lineToRelative(3.372f, -4.759f)
                lineToRelative(3.256f, 4.759f)
                horizontalLineToRelative(5.478f)
                lineToRelative(-5.934f, -8.712f)
                lineToRelative(0.599f, -0.846f)
                lineToRelative(6.491f, 9.558f)
                close()
                moveToRelative(0f, 0f)
            }
        }.build()
        return _Thefinals!!
    }

@Suppress("ObjectPropertyName")
private var _Thefinals: ImageVector? = null
