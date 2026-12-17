package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Playstation2: ImageVector
    get() {
        if (_Playstation2 != null) {
            return _Playstation2!!
        }
        _Playstation2 = ImageVector.Builder(
            name = "Playstation2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.46f, 13.779f)
                verticalLineToRelative(0.292f)
                horizontalLineToRelative(4.142f)
                verticalLineToRelative(-3.85f)
                horizontalLineToRelative(3.796f)
                verticalLineTo(9.93f)
                horizontalLineToRelative(-4.115f)
                verticalLineToRelative(3.85f)
                close()
                moveToRelative(16.248f, -3.558f)
                verticalLineToRelative(1.62f)
                horizontalLineToRelative(-7.195f)
                verticalLineToRelative(2.23f)
                horizontalLineTo(24f)
                verticalLineToRelative(-0.292f)
                horizontalLineToRelative(-7.168f)
                verticalLineToRelative(-1.646f)
                horizontalLineTo(24f)
                verticalLineTo(9.929f)
                horizontalLineToRelative(-7.487f)
                verticalLineToRelative(0.292f)
                close()
                moveToRelative(-16.513f, 0f)
                verticalLineToRelative(1.62f)
                horizontalLineTo(0f)
                verticalLineToRelative(2.23f)
                horizontalLineToRelative(0.292f)
                verticalLineToRelative(-1.938f)
                horizontalLineTo(7.46f)
                verticalLineTo(9.929f)
                horizontalLineTo(0f)
                verticalLineToRelative(0.292f)
                close()
            }
        }.build()
        return _Playstation2!!
    }

@Suppress("ObjectPropertyName")
private var _Playstation2: ImageVector? = null
