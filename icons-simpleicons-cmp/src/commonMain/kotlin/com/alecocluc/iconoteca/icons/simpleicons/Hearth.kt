package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hearth: ImageVector
    get() {
        if (_Hearth != null) {
            return _Hearth!!
        }
        _Hearth = ImageVector.Builder(
            name = "Hearth",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.1958f, 10.318f)
                verticalLineToRelative(9.576f)
                lineTo(0.4531f, 24f)
                verticalLineToRelative(-9.3298f)
                close()
                moveToRelative(7.6591f, -4.162f)
                lineToRelative(7.692f, 4.1616f)
                verticalLineToRelative(9.5736f)
                lineTo(15.8532f, 24f)
                verticalLineToRelative(-9.3302f)
                lineToRelative(-7.6577f, -4.3522f)
                close()
                moveTo(8.196f, 0f)
                verticalLineToRelative(9.576f)
                lineTo(0.453f, 13.8027f)
                verticalLineToRelative(-9.648f)
                close()
            }
        }.build()
        return _Hearth!!
    }

@Suppress("ObjectPropertyName")
private var _Hearth: ImageVector? = null
