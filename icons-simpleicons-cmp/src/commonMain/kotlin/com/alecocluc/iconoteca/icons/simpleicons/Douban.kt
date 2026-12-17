package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Douban: ImageVector
    get() {
        if (_Douban != null) {
            return _Douban!!
        }
        _Douban = ImageVector.Builder(
            name = "Douban",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.51f, 3.06f)
                horizontalLineToRelative(22.98f)
                verticalLineTo(0.755f)
                horizontalLineTo(0.51f)
                verticalLineTo(3.06f)
                close()
                moveToRelative(20.976f, 2.537f)
                verticalLineToRelative(9.608f)
                horizontalLineToRelative(-2.137f)
                lineToRelative(-1.669f, 5.76f)
                horizontalLineTo(24f)
                verticalLineToRelative(2.28f)
                horizontalLineTo(0f)
                verticalLineToRelative(-2.28f)
                horizontalLineToRelative(6.32f)
                lineToRelative(-1.67f, -5.76f)
                horizontalLineTo(2.515f)
                verticalLineTo(5.597f)
                horizontalLineToRelative(18.972f)
                close()
                moveToRelative(-5.066f, 9.608f)
                horizontalLineTo(7.58f)
                lineToRelative(1.67f, 5.76f)
                horizontalLineToRelative(5.501f)
                lineToRelative(1.67f, -5.76f)
                close()
                moveTo(18.367f, 7.9f)
                horizontalLineTo(5.634f)
                verticalLineToRelative(5.025f)
                horizontalLineToRelative(12.733f)
                verticalLineTo(7.9f)
                close()
            }
        }.build()
        return _Douban!!
    }

@Suppress("ObjectPropertyName")
private var _Douban: ImageVector? = null
