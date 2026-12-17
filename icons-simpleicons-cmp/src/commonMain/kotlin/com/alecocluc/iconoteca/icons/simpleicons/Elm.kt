package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Elm: ImageVector
    get() {
        if (_Elm != null) {
            return _Elm!!
        }
        _Elm = ImageVector.Builder(
            name = "Elm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.986f, 12.806f)
                verticalLineTo(23.2f)
                lineToRelative(-5.197f, -5.197f)
                close()
                moveTo(6.796f, 6.01f)
                horizontalLineTo(17.19f)
                lineToRelative(-5.197f, 5.197f)
                close()
                moveToRelative(9.275f, -1.12f)
                horizontalLineTo(5.677f)
                lineTo(0.8f, 0.015f)
                horizontalLineToRelative(10.394f)
                close()
                moveToRelative(7.116f, 7.117f)
                lineTo(17.99f, 6.81f)
                lineToRelative(-5.197f, 5.197f)
                lineToRelative(5.197f, 5.197f)
                close()
                moveToRelative(0.813f, -0.813f)
                lineTo(12.806f, 0f)
                horizontalLineTo(24f)
                close()
                moveTo(0f, 23.2f)
                verticalLineTo(0.813f)
                lineToRelative(11.194f, 11.194f)
                close()
                moveToRelative(23.187f, 0.8f)
                horizontalLineTo(0.8f)
                lineToRelative(11.193f, -11.194f)
                close()
            }
        }.build()
        return _Elm!!
    }

@Suppress("ObjectPropertyName")
private var _Elm: ImageVector? = null
