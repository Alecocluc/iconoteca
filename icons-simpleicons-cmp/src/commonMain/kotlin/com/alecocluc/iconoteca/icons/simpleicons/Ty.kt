package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ty: ImageVector
    get() {
        if (_Ty != null) {
            return _Ty!!
        }
        _Ty = ImageVector.Builder(
            name = "Ty",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 3.84f)
                horizontalLineTo(13.92f)
                verticalLineTo(0f)
                horizontalLineToRelative(-12f)
                verticalLineToRelative(3.84f)
                horizontalLineTo(0f)
                verticalLineToRelative(9.12f)
                horizontalLineToRelative(1.92f)
                verticalLineToRelative(7.147f)
                arcTo(3.893f, 3.893f, 0f, false, false, 5.813f, 24f)
                horizontalLineTo(24f)
                verticalLineToRelative(-9.12f)
                horizontalLineTo(13.92f)
                verticalLineToRelative(-1.92f)
                horizontalLineToRelative(6.187f)
                arcTo(3.893f, 3.893f, 0f, false, false, 24f, 9.067f)
                close()
            }
        }.build()
        return _Ty!!
    }

@Suppress("ObjectPropertyName")
private var _Ty: ImageVector? = null
