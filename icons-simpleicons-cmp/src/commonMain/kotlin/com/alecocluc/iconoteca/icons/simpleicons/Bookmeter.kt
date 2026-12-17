package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bookmeter: ImageVector
    get() {
        if (_Bookmeter != null) {
            return _Bookmeter!!
        }
        _Bookmeter = ImageVector.Builder(
            name = "Bookmeter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.678f, 14.262f)
                horizontalLineToRelative(6.089f)
                verticalLineTo(24f)
                horizontalLineTo(0.678f)
                verticalLineToRelative(-9.738f)
                close()
                moveToRelative(8.215f, 9.717f)
                horizontalLineToRelative(6.089f)
                verticalLineTo(7.11f)
                horizontalLineTo(8.893f)
                verticalLineToRelative(16.869f)
                close()
                moveTo(17.234f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(6.089f)
                verticalLineTo(0f)
                horizontalLineToRelative(-6.089f)
                close()
            }
        }.build()
        return _Bookmeter!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmeter: ImageVector? = null
