package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Myget: ImageVector
    get() {
        if (_Myget != null) {
            return _Myget!!
        }
        _Myget = ImageVector.Builder(
            name = "Myget",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.96f, 0f)
                lineTo(1.1f, 4.34f)
                verticalLineToRelative(14.28f)
                lineTo(11.9f, 24f)
                lineToRelative(11f, -5.38f)
                verticalLineTo(13.8f)
                horizontalLineToRelative(-3.2f)
                verticalLineToRelative(2.87f)
                lineToRelative(-7.8f, 3.83f)
                lineToRelative(-7.64f, -3.83f)
                verticalLineTo(8.02f)
                lineToRelative(7.64f, 3.72f)
                lineToRelative(10.8f, -5.6f)
                close()
                moveToRelative(-0.24f, 3.53f)
                lineTo(16.02f, 6f)
                lineToRelative(-4.15f, 2.17f)
                lineToRelative(-5.22f, -2.56f)
                close()
            }
        }.build()
        return _Myget!!
    }

@Suppress("ObjectPropertyName")
private var _Myget: ImageVector? = null
