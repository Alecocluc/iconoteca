package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pandoc: ImageVector
    get() {
        if (_Pandoc != null) {
            return _Pandoc!!
        }
        _Pandoc = ImageVector.Builder(
            name = "Pandoc",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.259f, 0f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, -0.925f, 0.837f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, 0.75f, 0.837f)
                horizontalLineToRelative(1.953f)
                lineTo(3.778f, 23.163f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, 0.75f, 0.837f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0.924f, -0.837f)
                lineToRelative(2.26f, -21.489f)
                horizontalLineToRelative(2.51f)
                quadTo(9.095f, 12.419f, 7.964f, 23.163f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, 0.75f, 0.837f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0.925f, -0.837f)
                lineToRelative(0.997f, -9.489f)
                horizontalLineToRelative(8.372f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0.925f, -0.837f)
                lineToRelative(0.733f, -6.977f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -0.182f, -0.591f)
                lineTo(15.988f, 0.245f)
                arcTo(0.75f, 0.75f, 0f, false, false, 15.422f, 0f)
                close()
                moveToRelative(7.638f, 1.674f)
                horizontalLineTo(14.9f)
                lineToRelative(0.06f, 0.068f)
                lineToRelative(-0.403f, 3.84f)
                arcToRelative(0.494f, 0.494f, 0f, false, false, 0.5f, 0.558f)
                horizontalLineToRelative(3.84f)
                lineToRelative(0.06f, 0.067f)
                lineToRelative(-0.61f, 5.793f)
                horizontalLineToRelative(-7.534f)
                close()
            }
        }.build()
        return _Pandoc!!
    }

@Suppress("ObjectPropertyName")
private var _Pandoc: ImageVector? = null
