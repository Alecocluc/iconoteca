package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vercel: ImageVector
    get() {
        if (_Vercel != null) {
            return _Vercel!!
        }
        _Vercel = ImageVector.Builder(
            name = "Vercel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 1.608f)
                lineToRelative(12f, 20.784f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Vercel!!
    }

@Suppress("ObjectPropertyName")
private var _Vercel: ImageVector? = null
