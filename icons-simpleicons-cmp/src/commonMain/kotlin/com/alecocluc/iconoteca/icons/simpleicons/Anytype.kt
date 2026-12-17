package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Anytype: ImageVector
    get() {
        if (_Anytype != null) {
            return _Anytype!!
        }
        _Anytype = ImageVector.Builder(
            name = "Anytype",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.333f, 0f)
                horizontalLineToRelative(13.334f)
                arcTo(5.322f, 5.322f, 0f, false, true, 24f, 5.333f)
                verticalLineToRelative(13.334f)
                arcTo(5.322f, 5.322f, 0f, false, true, 18.667f, 24f)
                horizontalLineTo(5.333f)
                arcTo(5.322f, 5.322f, 0f, false, true, 0f, 18.667f)
                verticalLineTo(5.333f)
                arcTo(5.322f, 5.322f, 0f, false, true, 5.333f, 0f)
                close()
                moveToRelative(10.334f, 7.667f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6.344f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, 0f)
                verticalLineToRelative(11.666f)
                horizontalLineToRelative(3f)
                verticalLineTo(7.667f)
                close()
                moveTo(9.5f, 19.333f)
                arcToRelative(4.833f, 4.833f, 0f, true, false, 0f, -9.666f)
                arcToRelative(4.833f, 4.833f, 0f, false, false, 0f, 9.666f)
                close()
            }
        }.build()
        return _Anytype!!
    }

@Suppress("ObjectPropertyName")
private var _Anytype: ImageVector? = null
