package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pexels: ImageVector
    get() {
        if (_Pexels != null) {
            return _Pexels!!
        }
        _Pexels = ImageVector.Builder(
            name = "Pexels",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.5f, 0f)
                arcTo(1.5f, 1.5f, 0f, false, false, 0f, 1.5f)
                verticalLineToRelative(21f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1.5f, 24f)
                horizontalLineToRelative(21f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.5f, -1.5f)
                verticalLineToRelative(-21f)
                arcTo(1.5f, 1.5f, 0f, false, false, 22.5f, 0f)
                horizontalLineToRelative(-21f)
                close()
                moveToRelative(6.75f, 6.75f)
                horizontalLineToRelative(5.2715f)
                arcToRelative(3.843f, 3.843f, 0f, false, true, 0.627f, 7.6348f)
                verticalLineTo(17.25f)
                horizontalLineTo(8.25f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(1.5f, 1.5f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(2.8984f)
                verticalLineToRelative(-2.8145f)
                horizontalLineToRelative(0.873f)
                arcToRelative(2.343f, 2.343f, 0f, true, false, 0f, -4.6855f)
                horizontalLineTo(9.75f)
                close()
            }
        }.build()
        return _Pexels!!
    }

@Suppress("ObjectPropertyName")
private var _Pexels: ImageVector? = null
