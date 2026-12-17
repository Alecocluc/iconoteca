package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gitter: ImageVector
    get() {
        if (_Gitter != null) {
            return _Gitter!!
        }
        _Gitter = ImageVector.Builder(
            name = "Gitter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.501f, 4.001f)
                horizontalLineTo(10.5f)
                verticalLineTo(24f)
                horizontalLineTo(8.501f)
                verticalLineTo(4.001f)
                close()
                moveToRelative(6.999f, 0f)
                verticalLineTo(24f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4.001f)
                horizontalLineToRelative(2f)
                close()
                moveTo(3.5f, 0f)
                horizontalLineToRelative(2.001f)
                verticalLineToRelative(15f)
                horizontalLineTo(3.5f)
                verticalLineTo(0f)
                close()
                moveToRelative(15f, 4.001f)
                horizontalLineToRelative(2f)
                verticalLineTo(15f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4.001f)
                close()
            }
        }.build()
        return _Gitter!!
    }

@Suppress("ObjectPropertyName")
private var _Gitter: ImageVector? = null
