package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hexo: ImageVector
    get() {
        if (_Hexo != null) {
            return _Hexo!!
        }
        _Hexo = ImageVector.Builder(
            name = "Hexo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.02f, 0f)
                lineTo(1.596f, 6.02f)
                lineToRelative(-0.02f, 12f)
                lineTo(11.978f, 24f)
                lineToRelative(10.426f, -6.02f)
                lineToRelative(0.02f, -12f)
                close()
                moveToRelative(4.828f, 17.14f)
                lineToRelative(-0.96f, 0.558f)
                lineToRelative(-0.969f, -0.574f)
                verticalLineTo(12.99f)
                horizontalLineTo(9.081f)
                verticalLineToRelative(4.15f)
                lineToRelative(-0.96f, 0.558f)
                lineToRelative(-0.969f, -0.574f)
                verticalLineTo(6.854f)
                lineToRelative(0.964f, -0.552f)
                lineToRelative(0.965f, 0.563f)
                verticalLineToRelative(4.145f)
                horizontalLineToRelative(5.838f)
                verticalLineTo(6.86f)
                lineToRelative(0.965f, -0.552f)
                lineToRelative(0.964f, 0.563f)
                close()
            }
        }.build()
        return _Hexo!!
    }

@Suppress("ObjectPropertyName")
private var _Hexo: ImageVector? = null
