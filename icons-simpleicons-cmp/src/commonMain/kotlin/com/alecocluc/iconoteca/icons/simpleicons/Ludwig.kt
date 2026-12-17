package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ludwig: ImageVector
    get() {
        if (_Ludwig != null) {
            return _Ludwig!!
        }
        _Ludwig = ImageVector.Builder(
            name = "Ludwig",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                close()
                moveToRelative(13.714f, 10.286f)
                verticalLineTo(3.429f)
                horizontalLineToRelative(-3.428f)
                verticalLineToRelative(10.285f)
                horizontalLineTo(20.57f)
                verticalLineTo(3.43f)
                horizontalLineToRelative(-3.428f)
                verticalLineToRelative(6.857f)
                horizontalLineToRelative(-3.429f)
                close()
                moveToRelative(-6.857f, 6.857f)
                verticalLineTo(3.429f)
                horizontalLineTo(3.43f)
                verticalLineTo(20.57f)
                horizontalLineToRelative(17.14f)
                verticalLineToRelative(-3.428f)
                horizontalLineTo(6.857f)
                close()
            }
        }.build()
        return _Ludwig!!
    }

@Suppress("ObjectPropertyName")
private var _Ludwig: ImageVector? = null
