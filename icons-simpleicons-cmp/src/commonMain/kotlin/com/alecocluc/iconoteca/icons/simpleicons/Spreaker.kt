package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Spreaker: ImageVector
    get() {
        if (_Spreaker != null) {
            return _Spreaker!!
        }
        _Spreaker = ImageVector.Builder(
            name = "Spreaker",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.615f, 0f)
                lineToRelative(-5.64f, 6.54f)
                lineTo(0.529f, 4.718f)
                lineToRelative(8.68f, 7.372f)
                lineToRelative(-8.537f, 7.463f)
                lineToRelative(8.411f, -1.984f)
                lineTo(14.843f, 24f)
                lineToRelative(0.71f, -8.601f)
                lineToRelative(7.918f, -3.483f)
                lineToRelative(-7.963f, -3.33f)
                lineTo(14.621f, 0f)
                horizontalLineToRelative(-0.006f)
                close()
            }
        }.build()
        return _Spreaker!!
    }

@Suppress("ObjectPropertyName")
private var _Spreaker: ImageVector? = null
