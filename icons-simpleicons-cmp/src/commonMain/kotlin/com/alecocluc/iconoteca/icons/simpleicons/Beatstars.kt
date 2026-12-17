package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Beatstars: ImageVector
    get() {
        if (_Beatstars != null) {
            return _Beatstars!!
        }
        _Beatstars = ImageVector.Builder(
            name = "Beatstars",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.217f, 11.996f)
                lineToRelative(-3.308f, 1.079f)
                verticalLineToRelative(3.478f)
                lineToRelative(-2.052f, -2.818f)
                lineToRelative(-3.309f, 1.079f)
                lineToRelative(2.043f, -2.818f)
                lineToRelative(-2.043f, -2.819f)
                lineToRelative(3.31f, 1.08f)
                lineToRelative(2.05f, -2.819f)
                verticalLineToRelative(3.487f)
                close()
                moveToRelative(0f, 0f)
                verticalLineToRelative(7.277f)
                horizontalLineTo(6.854f)
                verticalLineTo(4.584f)
                horizontalLineToRelative(10.363f)
                verticalLineToRelative(7.412f)
                lineToRelative(4.585f, -1.49f)
                verticalLineToRelative(-7.67f)
                lineTo(19.135f, 0f)
                horizontalLineTo(2.198f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(16.92f)
                lineToRelative(2.684f, -2.685f)
                verticalLineToRelative(-7.83f)
                close()
            }
        }.build()
        return _Beatstars!!
    }

@Suppress("ObjectPropertyName")
private var _Beatstars: ImageVector? = null
