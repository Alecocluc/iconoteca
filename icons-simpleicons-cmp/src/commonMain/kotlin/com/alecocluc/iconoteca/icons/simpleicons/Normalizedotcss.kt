package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Normalizedotcss: ImageVector
    get() {
        if (_Normalizedotcss != null) {
            return _Normalizedotcss!!
        }
        _Normalizedotcss = ImageVector.Builder(
            name = "Normalizedotcss",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.427f, 6.361f)
                verticalLineToRelative(5.064f)
                lineToRelative(-5.381f, 0.705f)
                lineToRelative(7.058f, 0.924f)
                verticalLineToRelative(-1.915f)
                lineToRelative(5.469f, 6.5f)
                verticalLineToRelative(-5.064f)
                lineToRelative(5.382f, -0.705f)
                lineToRelative(-7.059f, -0.924f)
                verticalLineToRelative(1.914f)
                close()
                moveTo(12f, 0f)
                lineToRelative(12f, 12f)
                lineToRelative(-12f, 12f)
                lineTo(0f, 12f)
                close()
            }
        }.build()
        return _Normalizedotcss!!
    }

@Suppress("ObjectPropertyName")
private var _Normalizedotcss: ImageVector? = null
