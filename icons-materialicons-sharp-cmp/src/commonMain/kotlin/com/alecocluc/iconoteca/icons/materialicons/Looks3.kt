package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Looks3: ImageVector
    get() {
        if (_Looks3 != null) {
            return _Looks3!!
        }
        _Looks3 = ImageVector.Builder(
            name = "Looks3",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineTo(3.01f)
                verticalLineToRelative(18f)
                horizontalLineTo(21f)
                verticalLineTo(3f)
                close()
                moveToRelative(-5.99f, 14f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(6.01f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _Looks3!!
    }

@Suppress("ObjectPropertyName")
private var _Looks3: ImageVector? = null
