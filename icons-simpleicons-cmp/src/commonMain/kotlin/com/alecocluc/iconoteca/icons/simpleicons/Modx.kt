package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Modx: ImageVector
    get() {
        if (_Modx != null) {
            return _Modx!!
        }
        _Modx = ImageVector.Builder(
            name = "Modx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.145f, 9.49f)
                lineToRelative(4.47f, -7.19f)
                horizontalLineTo(12.118f)
                lineToRelative(-1.24f, 2.023f)
                close()
                moveTo(2.92f, 0f)
                verticalLineToRelative(11.497f)
                lineToRelative(2.48f, 1.55f)
                lineToRelative(13.435f, -3.1f)
                close()
                moveToRelative(18.16f, 24f)
                verticalLineTo(12.503f)
                lineToRelative(-1.984f, -1.263f)
                lineToRelative(-5.168f, 8.267f)
                close()
                moveTo(5.165f, 14.053f)
                lineToRelative(-4.78f, 7.648f)
                horizontalLineToRelative(11.497f)
                lineTo(18.6f, 10.953f)
                close()
            }
        }.build()
        return _Modx!!
    }

@Suppress("ObjectPropertyName")
private var _Modx: ImageVector? = null
