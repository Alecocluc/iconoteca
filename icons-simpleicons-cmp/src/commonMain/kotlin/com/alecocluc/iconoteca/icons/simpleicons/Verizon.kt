package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Verizon: ImageVector
    get() {
        if (_Verizon != null) {
            return _Verizon!!
        }
        _Verizon = ImageVector.Builder(
            name = "Verizon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.302f, 0f)
                horizontalLineTo(22f)
                verticalLineToRelative(0.003f)
                lineTo(10.674f, 24f)
                horizontalLineTo(7.662f)
                lineTo(2f, 12f)
                horizontalLineToRelative(3.727f)
                lineToRelative(3.449f, 7.337f)
                close()
            }
        }.build()
        return _Verizon!!
    }

@Suppress("ObjectPropertyName")
private var _Verizon: ImageVector? = null
