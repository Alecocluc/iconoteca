package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mural: ImageVector
    get() {
        if (_Mural != null) {
            return _Mural!!
        }
        _Mural = ImageVector.Builder(
            name = "Mural",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.53f, 8.118f)
                horizontalLineTo(24f)
                verticalLineToRelative(13.258f)
                horizontalLineToRelative(-3.47f)
                verticalLineTo(8.118f)
                close()
                moveTo(5.497f, 6.094f)
                arcTo(2.03f, 2.03f, 0f, false, true, 7.524f, 8.12f)
                horizontalLineToRelative(3.47f)
                arcToRelative(5.503f, 5.503f, 0f, false, false, -5.497f, -5.497f)
                arcTo(5.503f, 5.503f, 0f, false, false, 0f, 8.121f)
                horizontalLineToRelative(3.47f)
                arcToRelative(2.03f, 2.03f, 0f, false, true, 2.027f, -2.027f)
                close()
                moveToRelative(2.027f, 15.285f)
                lineToRelative(3.47f, -0.002f)
                verticalLineTo(8.12f)
                horizontalLineToRelative(-3.47f)
                verticalLineToRelative(13.258f)
                close()
                moveToRelative(8.952f, -0.005f)
                verticalLineToRelative(-3.468f)
                horizontalLineToRelative(-3.47f)
                lineToRelative(-2.013f, 0.001f)
                verticalLineToRelative(3.47f)
                lineToRelative(5.483f, -0.003f)
                close()
                moveToRelative(0f, -13.256f)
                arcToRelative(2.03f, 2.03f, 0f, false, true, 2.027f, -2.027f)
                verticalLineTo(2.62f)
                arcToRelative(5.503f, 5.503f, 0f, false, false, -5.497f, 5.497f)
                verticalLineToRelative(9.788f)
                horizontalLineToRelative(3.47f)
                verticalLineTo(8.118f)
                close()
                moveToRelative(4.055f, 0f)
                horizontalLineTo(24f)
                arcToRelative(5.503f, 5.503f, 0f, false, false, -5.497f, -5.497f)
                verticalLineToRelative(3.47f)
                arcToRelative(2.03f, 2.03f, 0f, false, true, 2.027f, 2.027f)
                close()
                moveTo(0f, 21.378f)
                horizontalLineToRelative(3.47f)
                verticalLineTo(8.122f)
                horizontalLineTo(0f)
                verticalLineTo(21.38f)
                close()
            }
        }.build()
        return _Mural!!
    }

@Suppress("ObjectPropertyName")
private var _Mural: ImageVector? = null
