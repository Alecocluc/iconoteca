package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Twitch: ImageVector
    get() {
        if (_Twitch != null) {
            return _Twitch!!
        }
        _Twitch = ImageVector.Builder(
            name = "Twitch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.571f, 4.714f)
                horizontalLineToRelative(1.715f)
                verticalLineToRelative(5.143f)
                horizontalLineTo(11.57f)
                close()
                moveToRelative(4.715f, 0f)
                horizontalLineTo(18f)
                verticalLineToRelative(5.143f)
                horizontalLineToRelative(-1.714f)
                close()
                moveTo(6f, 0f)
                lineTo(1.714f, 4.286f)
                verticalLineToRelative(15.428f)
                horizontalLineToRelative(5.143f)
                verticalLineTo(24f)
                lineToRelative(4.286f, -4.286f)
                horizontalLineToRelative(3.428f)
                lineTo(22.286f, 12f)
                verticalLineTo(0f)
                close()
                moveToRelative(14.571f, 11.143f)
                lineToRelative(-3.428f, 3.428f)
                horizontalLineToRelative(-3.429f)
                lineToRelative(-3f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(6.857f)
                verticalLineTo(1.714f)
                horizontalLineToRelative(13.714f)
                close()
            }
        }.build()
        return _Twitch!!
    }

@Suppress("ObjectPropertyName")
private var _Twitch: ImageVector? = null
