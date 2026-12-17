package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pandora: ImageVector
    get() {
        if (_Pandora != null) {
            return _Pandora!!
        }
        _Pandora = ImageVector.Builder(
            name = "Pandora",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.882f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(8.32f)
                arcToRelative(1.085f, 1.085f, 0f, false, false, 1.085f, -1.085f)
                verticalLineToRelative(-4.61f)
                horizontalLineToRelative(1.612f)
                curveToRelative(7.88f, 0f, 11.103f, -4.442f, 11.103f, -9.636f)
                curveTo(22.119f, 2.257f, 17.247f, 0f, 12.662f, 0f)
                horizontalLineTo(1.882f)
                close()
            }
        }.build()
        return _Pandora!!
    }

@Suppress("ObjectPropertyName")
private var _Pandora: ImageVector? = null
