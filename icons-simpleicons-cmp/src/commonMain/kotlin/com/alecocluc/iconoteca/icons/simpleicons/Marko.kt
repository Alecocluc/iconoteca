package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Marko: ImageVector
    get() {
        if (_Marko != null) {
            return _Marko!!
        }
        _Marko = ImageVector.Builder(
            name = "Marko",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.4f, 5.46f)
                horizontalLineToRelative(-3.39f)
                lineToRelative(-2.3f, 3.77f)
                lineTo(7.4f, 5.46f)
                horizontalLineTo(4f)
                lineToRelative(-4f, 6.55f)
                lineToRelative(4f, 6.53f)
                horizontalLineToRelative(3.39f)
                lineToRelative(-4f, -6.54f)
                lineTo(5.7f, 8.23f)
                lineTo(8.01f, 12f)
                horizontalLineToRelative(3.39f)
                lineToRelative(2.31f, -3.78f)
                lineTo(16.03f, 12f)
                lineToRelative(-4.01f, 6.54f)
                horizontalLineToRelative(3.39f)
                lineToRelative(4f, -6.54f)
                close()
                moveToRelative(4.6f, 0f)
                horizontalLineToRelative(-3.39f)
                lineToRelative(4f, 6.54f)
                lineToRelative(-4.01f, 6.54f)
                horizontalLineToRelative(3.39f)
                lineTo(24f, 12f)
                close()
            }
        }.build()
        return _Marko!!
    }

@Suppress("ObjectPropertyName")
private var _Marko: ImageVector? = null
