package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Apachearrow: ImageVector
    get() {
        if (_Apachearrow != null) {
            return _Apachearrow!!
        }
        _Apachearrow = ImageVector.Builder(
            name = "Apachearrow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0f, 2f)
                lineToRelative(10f, 10f)
                lineTo(0f, 22f)
                verticalLineToRelative(-4f)
                lineToRelative(6f, -6f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(7f, 0f)
                lineToRelative(10f, 10f)
                lineTo(7f, 22f)
                verticalLineToRelative(-4f)
                lineToRelative(6f, -6f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(7f, 0f)
                lineToRelative(10f, 10f)
                lineToRelative(-10f, 10f)
                verticalLineToRelative(-4f)
                lineToRelative(6f, -6f)
                lineToRelative(-6f, -6f)
                close()
            }
        }.build()
        return _Apachearrow!!
    }

@Suppress("ObjectPropertyName")
private var _Apachearrow: ImageVector? = null
