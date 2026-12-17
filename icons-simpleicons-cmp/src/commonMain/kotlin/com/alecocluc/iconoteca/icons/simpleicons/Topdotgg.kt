package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Topdotgg: ImageVector
    get() {
        if (_Topdotgg != null) {
            return _Topdotgg!!
        }
        _Topdotgg = ImageVector.Builder(
            name = "Topdotgg",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 4.3785f)
                horizontalLineToRelative(7.6215f)
                verticalLineTo(12f)
                horizontalLineTo(2.329f)
                arcTo(2.3212f, 2.3212f, 0f, false, true, 0.0077f, 9.6788f)
                close()
                moveToRelative(24f, 0f)
                horizontalLineTo(8.757f)
                verticalLineToRelative(15.243f)
                horizontalLineToRelative(3.1144f)
                arcToRelative(4.5071f, 4.5071f, 0f, false, false, 4.507f, -4.5071f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.1145f)
                arcTo(4.5073f, 4.5073f, 0f, false, false, 24f, 7.4929f)
                close()
            }
        }.build()
        return _Topdotgg!!
    }

@Suppress("ObjectPropertyName")
private var _Topdotgg: ImageVector? = null
