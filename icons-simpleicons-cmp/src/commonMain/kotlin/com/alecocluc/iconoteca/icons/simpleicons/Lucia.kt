package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Lucia: ImageVector
    get() {
        if (_Lucia != null) {
            return _Lucia!!
        }
        _Lucia = ImageVector.Builder(
            name = "Lucia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.382f, 20.714f)
                lineTo(12f, 0f)
                lineTo(3.618f, 20.714f)
                lineTo(2.288f, 24f)
                horizontalLineToRelative(19.423f)
                close()
                moveTo(12f, 13.61f)
                lineToRelative(-5.73f, 7.058f)
                lineToRelative(1.288f, -3.184f)
                lineTo(12f, 6.505f)
                lineToRelative(4.442f, 10.978f)
                lineToRelative(1.289f, 3.184f)
                close()
            }
        }.build()
        return _Lucia!!
    }

@Suppress("ObjectPropertyName")
private var _Lucia: ImageVector? = null
