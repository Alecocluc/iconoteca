package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Collaboraonline: ImageVector
    get() {
        if (_Collaboraonline != null) {
            return _Collaboraonline!!
        }
        _Collaboraonline = ImageVector.Builder(
            name = "Collaboraonline",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.852f, 0f)
                lineTo(3.55f, 5.303f)
                lineTo(10.247f, 12f)
                lineTo(3.55f, 18.698f)
                lineTo(8.852f, 24f)
                lineToRelative(12f, -12f)
                close()
                moveTo(3.147f, 5.706f)
                verticalLineToRelative(12.588f)
                lineTo(9.442f, 12f)
                close()
            }
        }.build()
        return _Collaboraonline!!
    }

@Suppress("ObjectPropertyName")
private var _Collaboraonline: ImageVector? = null
