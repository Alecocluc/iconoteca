package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pandas: ImageVector
    get() {
        if (_Pandas != null) {
            return _Pandas!!
        }
        _Pandas = ImageVector.Builder(
            name = "Pandas",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.922f, 0f)
                horizontalLineToRelative(2.623f)
                verticalLineToRelative(18.104f)
                horizontalLineToRelative(-2.623f)
                close()
                moveToRelative(-4.126f, 12.94f)
                horizontalLineToRelative(2.623f)
                verticalLineToRelative(2.57f)
                horizontalLineToRelative(-2.623f)
                close()
                moveToRelative(0f, -7.037f)
                horizontalLineToRelative(2.623f)
                verticalLineToRelative(5.446f)
                horizontalLineToRelative(-2.623f)
                close()
                moveToRelative(0f, 11.197f)
                horizontalLineToRelative(2.623f)
                verticalLineToRelative(5.446f)
                horizontalLineToRelative(-2.623f)
                close()
                moveTo(4.456f, 5.896f)
                horizontalLineToRelative(2.622f)
                verticalLineTo(24f)
                horizontalLineTo(4.455f)
                close()
                moveToRelative(4.213f, 2.559f)
                horizontalLineToRelative(2.623f)
                verticalLineToRelative(2.57f)
                horizontalLineTo(8.67f)
                close()
                moveToRelative(0f, 4.151f)
                horizontalLineToRelative(2.623f)
                verticalLineToRelative(5.447f)
                horizontalLineTo(8.67f)
                close()
                moveToRelative(0f, -11.187f)
                horizontalLineToRelative(2.623f)
                verticalLineToRelative(5.446f)
                horizontalLineTo(8.67f)
                close()
            }
        }.build()
        return _Pandas!!
    }

@Suppress("ObjectPropertyName")
private var _Pandas: ImageVector? = null
