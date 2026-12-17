package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Alpinedotjs: ImageVector
    get() {
        if (_Alpinedotjs != null) {
            return _Alpinedotjs!!
        }
        _Alpinedotjs = ImageVector.Builder(
            name = "Alpinedotjs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(24f, 12f)
                lineToRelative(-5.72f, 5.746f)
                lineToRelative(-5.724f, -5.741f)
                lineToRelative(5.724f, -5.75f)
                lineTo(24f, 12f)
                close()
                moveTo(5.72f, 6.254f)
                lineTo(0f, 12f)
                lineToRelative(5.72f, 5.746f)
                horizontalLineToRelative(11.44f)
                lineTo(5.72f, 6.254f)
                close()
            }
        }.build()
        return _Alpinedotjs!!
    }

@Suppress("ObjectPropertyName")
private var _Alpinedotjs: ImageVector? = null
