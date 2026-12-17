package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hyper: ImageVector
    get() {
        if (_Hyper != null) {
            return _Hyper!!
        }
        _Hyper = ImageVector.Builder(
            name = "Hyper",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.565f, 17.91f)
                horizontalLineTo(24f)
                verticalLineToRelative(1.964f)
                horizontalLineTo(13.565f)
                close()
                moveToRelative(-3.201f, -5.09f)
                lineToRelative(-9.187f, 8.003f)
                lineToRelative(2.86f, -7.004f)
                lineTo(0f, 11.179f)
                lineToRelative(9.187f, -8.002f)
                lineToRelative(-3.11f, 7.451f)
                close()
            }
        }.build()
        return _Hyper!!
    }

@Suppress("ObjectPropertyName")
private var _Hyper: ImageVector? = null
