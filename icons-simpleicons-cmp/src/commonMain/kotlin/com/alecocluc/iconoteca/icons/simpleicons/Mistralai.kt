package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mistralai: ImageVector
    get() {
        if (_Mistralai != null) {
            return _Mistralai!!
        }
        _Mistralai = ImageVector.Builder(
            name = "Mistralai",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.143f, 3.429f)
                verticalLineToRelative(3.428f)
                horizontalLineToRelative(-3.429f)
                verticalLineToRelative(3.429f)
                horizontalLineToRelative(-3.428f)
                verticalLineTo(6.857f)
                horizontalLineTo(6.857f)
                verticalLineTo(3.43f)
                horizontalLineTo(3.43f)
                verticalLineToRelative(13.714f)
                horizontalLineTo(0f)
                verticalLineToRelative(3.428f)
                horizontalLineToRelative(10.286f)
                verticalLineToRelative(-3.428f)
                horizontalLineTo(6.857f)
                verticalLineToRelative(-3.429f)
                horizontalLineToRelative(3.429f)
                verticalLineToRelative(3.429f)
                horizontalLineToRelative(3.429f)
                verticalLineToRelative(-3.429f)
                horizontalLineToRelative(3.428f)
                verticalLineToRelative(3.429f)
                horizontalLineToRelative(-3.428f)
                verticalLineToRelative(3.428f)
                horizontalLineTo(24f)
                verticalLineToRelative(-3.428f)
                horizontalLineToRelative(-3.43f)
                verticalLineTo(3.429f)
                close()
            }
        }.build()
        return _Mistralai!!
    }

@Suppress("ObjectPropertyName")
private var _Mistralai: ImageVector? = null
