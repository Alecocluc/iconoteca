package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hackernoon: ImageVector
    get() {
        if (_Hackernoon != null) {
            return _Hackernoon!!
        }
        _Hackernoon = ImageVector.Builder(
            name = "Hackernoon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.701f, 0f)
                verticalLineToRelative(6.223f)
                horizontalLineTo(8.85f)
                verticalLineTo(4.654f)
                horizontalLineToRelative(1.576f)
                verticalLineToRelative(7.842f)
                horizontalLineTo(12f)
                verticalLineTo(4.654f)
                horizontalLineToRelative(1.574f)
                verticalLineToRelative(1.569f)
                horizontalLineToRelative(3.15f)
                verticalLineTo(0f)
                close()
                moveToRelative(11.024f, 6.223f)
                verticalLineToRelative(3.136f)
                horizontalLineToRelative(1.574f)
                verticalLineTo(6.223f)
                close()
                moveToRelative(1.574f, 3.136f)
                verticalLineToRelative(4.705f)
                horizontalLineToRelative(1.576f)
                verticalLineToRelative(-1.568f)
                horizontalLineToRelative(1.574f)
                verticalLineToRelative(-1.568f)
                horizontalLineToRelative(-1.574f)
                verticalLineTo(9.359f)
                close()
                moveToRelative(0f, 4.705f)
                horizontalLineToRelative(-1.574f)
                verticalLineToRelative(3.137f)
                horizontalLineToRelative(1.574f)
                close()
                moveToRelative(-1.574f, 3.137f)
                horizontalLineToRelative(-3.15f)
                verticalLineToRelative(1.569f)
                horizontalLineTo(8.85f)
                verticalLineTo(17.2f)
                horizontalLineTo(5.7f)
                verticalLineTo(24f)
                horizontalLineToRelative(11.024f)
                close()
                moveToRelative(-11.024f, 0f)
                verticalLineToRelative(-3.137f)
                horizontalLineTo(4.125f)
                verticalLineToRelative(3.137f)
                close()
                moveToRelative(-1.576f, -3.137f)
                verticalLineTo(9.36f)
                horizontalLineTo(2.551f)
                verticalLineToRelative(4.705f)
                close()
                moveToRelative(0f, -4.705f)
                horizontalLineToRelative(1.576f)
                verticalLineTo(6.223f)
                horizontalLineTo(4.125f)
                close()
            }
        }.build()
        return _Hackernoon!!
    }

@Suppress("ObjectPropertyName")
private var _Hackernoon: ImageVector? = null
