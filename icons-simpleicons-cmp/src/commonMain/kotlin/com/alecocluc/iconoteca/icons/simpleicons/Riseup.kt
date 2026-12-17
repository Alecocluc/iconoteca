package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Riseup: ImageVector
    get() {
        if (_Riseup != null) {
            return _Riseup!!
        }
        _Riseup = ImageVector.Builder(
            name = "Riseup",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 24f)
                lineToRelative(-1.485f, -9.007f)
                lineToRelative(-8.961f, -1.738f)
                lineTo(8.16f, 9.06f)
                lineTo(7.045f, 0f)
                lineToRelative(6.495f, 6.414f)
                lineToRelative(8.271f, -3.861f)
                lineToRelative(-4.093f, 8.16f)
                lineToRelative(6.228f, 6.673f)
                lineToRelative(-9.024f, -1.372f)
                close()
            }
        }.build()
        return _Riseup!!
    }

@Suppress("ObjectPropertyName")
private var _Riseup: ImageVector? = null
