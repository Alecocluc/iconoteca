package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fsharp: ImageVector
    get() {
        if (_Fsharp != null) {
            return _Fsharp!!
        }
        _Fsharp = ImageVector.Builder(
            name = "Fsharp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 12f)
                lineTo(11.39f, 0.61f)
                verticalLineToRelative(5.695f)
                lineTo(5.695f, 12f)
                lineToRelative(5.695f, 5.695f)
                verticalLineToRelative(5.695f)
                lineTo(0f, 12f)
                close()
                moveToRelative(7.322f, 0f)
                lineToRelative(4.068f, -4.068f)
                verticalLineToRelative(8.136f)
                lineTo(7.322f, 12f)
                close()
                moveTo(24f, 12f)
                lineTo(12.203f, 0.61f)
                verticalLineToRelative(5.695f)
                lineTo(17.898f, 12f)
                lineToRelative(-5.695f, 5.695f)
                verticalLineToRelative(5.695f)
                lineTo(24f, 12f)
                close()
            }
        }.build()
        return _Fsharp!!
    }

@Suppress("ObjectPropertyName")
private var _Fsharp: ImageVector? = null
