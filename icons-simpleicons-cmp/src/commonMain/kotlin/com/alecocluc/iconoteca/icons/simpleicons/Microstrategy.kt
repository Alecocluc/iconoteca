package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Microstrategy: ImageVector
    get() {
        if (_Microstrategy != null) {
            return _Microstrategy!!
        }
        _Microstrategy = ImageVector.Builder(
            name = "Microstrategy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.095f, 2.572f)
                horizontalLineToRelative(5.827f)
                verticalLineToRelative(18.856f)
                horizontalLineTo(9.096f)
                close()
                moveTo(0f, 2.572f)
                horizontalLineToRelative(5.825f)
                verticalLineToRelative(18.856f)
                horizontalLineTo(0.001f)
                close()
                moveToRelative(18.174f, 0f)
                verticalLineToRelative(18.854f)
                horizontalLineTo(24f)
                verticalLineTo(8.33f)
                close()
            }
        }.build()
        return _Microstrategy!!
    }

@Suppress("ObjectPropertyName")
private var _Microstrategy: ImageVector? = null
