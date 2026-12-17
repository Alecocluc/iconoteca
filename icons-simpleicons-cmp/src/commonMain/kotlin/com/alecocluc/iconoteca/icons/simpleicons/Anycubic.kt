package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Anycubic: ImageVector
    get() {
        if (_Anycubic != null) {
            return _Anycubic!!
        }
        _Anycubic = ImageVector.Builder(
            name = "Anycubic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.762f, 0.534f)
                lineToRelative(8.728f, 3.481f)
                lineToRelative(8.469f, 7.449f)
                lineToRelative(-6.494f, -0.631f)
                lineTo(6.762f, 0.534f)
                close()
                moveToRelative(10.72f, 10.463f)
                lineToRelative(6.518f, 0.581f)
                lineToRelative(-7.826f, 8.749f)
                lineToRelative(-8.649f, 3.139f)
                lineToRelative(9.957f, -12.469f)
                close()
                moveTo(6.592f, 0.601f)
                lineToRelative(10.699f, 10.331f)
                lineTo(7.355f, 23.44f)
                lineTo(0f, 12.465f)
                lineTo(6.592f, 0.601f)
                close()
            }
        }.build()
        return _Anycubic!!
    }

@Suppress("ObjectPropertyName")
private var _Anycubic: ImageVector? = null
