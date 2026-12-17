package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Stockx: ImageVector
    get() {
        if (_Stockx != null) {
            return _Stockx!!
        }
        _Stockx = ImageVector.Builder(
            name = "Stockx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.74f, 16.5f)
                lineTo(22.5f, 24f)
                verticalLineToRelative(-6f)
                lineToRelative(-7f, -6f)
                lineToRelative(7f, -6f)
                verticalLineTo(0f)
                lineTo(10.26f, 10.5f)
                verticalLineToRelative(-3f)
                lineTo(1.5f, 0f)
                verticalLineToRelative(6f)
                lineToRelative(7f, 6f)
                lineToRelative(-7f, 6f)
                verticalLineToRelative(6f)
                lineToRelative(12.24f, -10.5f)
                close()
            }
        }.build()
        return _Stockx!!
    }

@Suppress("ObjectPropertyName")
private var _Stockx: ImageVector? = null
