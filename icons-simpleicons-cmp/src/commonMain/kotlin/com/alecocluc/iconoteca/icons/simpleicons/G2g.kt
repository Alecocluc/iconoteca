package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.G2g: ImageVector
    get() {
        if (_G2g != null) {
            return _G2g!!
        }
        _G2g = ImageVector.Builder(
            name = "G2g",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(4.357f)
                horizontalLineToRelative(19.643f)
                verticalLineToRelative(6.43f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(0f, 6.44f)
                verticalLineTo(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(12.805f)
                horizontalLineTo(6.648f)
                verticalLineToRelative(4.36f)
                horizontalLineToRelative(12.995f)
                verticalLineToRelative(2.478f)
                horizontalLineTo(4.357f)
                verticalLineToRelative(-8.846f)
                horizontalLineToRelative(12.995f)
                verticalLineTo(6.439f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _G2g!!
    }

@Suppress("ObjectPropertyName")
private var _G2g: ImageVector? = null
