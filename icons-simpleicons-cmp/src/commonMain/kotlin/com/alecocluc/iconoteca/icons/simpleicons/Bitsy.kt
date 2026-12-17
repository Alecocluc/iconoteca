package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bitsy: ImageVector
    get() {
        if (_Bitsy != null) {
            return _Bitsy!!
        }
        _Bitsy = ImageVector.Builder(
            name = "Bitsy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.143f, 12f)
                verticalLineToRelative(10.29f)
                horizontalLineToRelative(-3.429f)
                verticalLineToRelative(-3.43f)
                horizontalLineTo(6.857f)
                verticalLineToRelative(3.43f)
                horizontalLineTo(3.43f)
                verticalLineToRelative(-6.86f)
                horizontalLineTo(0f)
                verticalLineTo(1.71f)
                horizontalLineToRelative(3.429f)
                verticalLineToRelative(3.43f)
                horizontalLineToRelative(3.428f)
                verticalLineTo(1.71f)
                horizontalLineToRelative(3.429f)
                verticalLineTo(12f)
                close()
                moveToRelative(3.428f, -3.43f)
                verticalLineTo(1.71f)
                horizontalLineTo(24f)
                verticalLineToRelative(6.86f)
                close()
                moveTo(17.143f, 12f)
                verticalLineTo(8.57f)
                horizontalLineToRelative(3.428f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _Bitsy!!
    }

@Suppress("ObjectPropertyName")
private var _Bitsy: ImageVector? = null
