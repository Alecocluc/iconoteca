package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rakuten: ImageVector
    get() {
        if (_Rakuten != null) {
            return _Rakuten!!
        }
        _Rakuten = ImageVector.Builder(
            name = "Rakuten",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.277f, 21.3f)
                lineTo(3.939f, 24f)
                lineTo(0.722f, 21.3f)
                horizontalLineToRelative(22.555f)
                close()
                moveTo(7.6f, 19.276f)
                horizontalLineTo(3.939f)
                verticalLineTo(0f)
                horizontalLineToRelative(6.052f)
                arcToRelative(6.653f, 6.653f, 0f, false, true, 6.65f, 6.646f)
                curveToRelative(0f, 2.234f, -1.108f, 4.204f, -2.799f, 5.418f)
                lineToRelative(5.418f, 7.211f)
                horizontalLineToRelative(-4.585f)
                lineToRelative(-4.486f, -5.979f)
                horizontalLineTo(7.6f)
                verticalLineToRelative(5.98f)
                close()
                moveToRelative(0f, -9.64f)
                horizontalLineToRelative(2.392f)
                arcToRelative(2.992f, 2.992f, 0f, false, false, 2.989f, -2.989f)
                arcToRelative(2.994f, 2.994f, 0f, false, false, -2.989f, -2.986f)
                horizontalLineTo(7.6f)
                verticalLineToRelative(5.975f)
                close()
            }
        }.build()
        return _Rakuten!!
    }

@Suppress("ObjectPropertyName")
private var _Rakuten: ImageVector? = null
