package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bambulab: ImageVector
    get() {
        if (_Bambulab != null) {
            return _Bambulab!!
        }
        _Bambulab = ImageVector.Builder(
            name = "Bambulab",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.662f, 24f)
                verticalLineTo(8.959f)
                lineToRelative(8.535f, 3.369f)
                verticalLineTo(24f)
                close()
                moveToRelative(-9.859f, -0.003f)
                verticalLineToRelative(-7.521f)
                lineToRelative(8.534f, -3.371f)
                lineToRelative(-0.001f, 10.892f)
                close()
                moveTo(2.803f, 0f)
                horizontalLineToRelative(8.533f)
                lineToRelative(0.001f, 11.672f)
                lineToRelative(-8.534f, 3.369f)
                close()
                moveToRelative(9.859f, 0f)
                horizontalLineToRelative(8.535f)
                verticalLineToRelative(10.892f)
                lineToRelative(-8.535f, -3.371f)
                close()
            }
        }.build()
        return _Bambulab!!
    }

@Suppress("ObjectPropertyName")
private var _Bambulab: ImageVector? = null
