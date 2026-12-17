package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vitess: ImageVector
    get() {
        if (_Vitess != null) {
            return _Vitess!!
        }
        _Vitess = ImageVector.Builder(
            name = "Vitess",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.206f, 1.045f)
                lineToRelative(-7.217f, 13.186f)
                lineTo(4.817f, 1.045f)
                horizontalLineTo(0f)
                lineToRelative(11.904f, 21.91f)
                lineTo(24f, 1.045f)
                horizontalLineToRelative(-4.794f)
                close()
            }
        }.build()
        return _Vitess!!
    }

@Suppress("ObjectPropertyName")
private var _Vitess: ImageVector? = null
