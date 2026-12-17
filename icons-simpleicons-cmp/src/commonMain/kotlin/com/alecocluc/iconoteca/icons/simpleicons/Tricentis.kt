package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tricentis: ImageVector
    get() {
        if (_Tricentis != null) {
            return _Tricentis!!
        }
        _Tricentis = ImageVector.Builder(
            name = "Tricentis",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.271f, 10.42f)
                lineTo(6.86f, 3.006f)
                lineTo(9.833f, 0.034f)
                lineToRelative(4.438f, 4.438f)
                lineTo(18.742f, 0f)
                lineToRelative(2.974f, 2.974f)
                close()
                moveTo(9.825f, 24f)
                lineToRelative(-2.973f, -2.974f)
                lineToRelative(7.445f, -7.445f)
                lineToRelative(7.412f, 7.412f)
                lineToRelative(-2.974f, 2.973f)
                lineToRelative(-4.438f, -4.437f)
                close()
                moveToRelative(-4.567f, -4.568f)
                lineToRelative(-2.974f, -2.974f)
                lineToRelative(4.47f, -4.47f)
                lineToRelative(-4.437f, -4.439f)
                lineToRelative(2.974f, -2.974f)
                lineToRelative(7.412f, 7.412f)
                close()
            }
        }.build()
        return _Tricentis!!
    }

@Suppress("ObjectPropertyName")
private var _Tricentis: ImageVector? = null
