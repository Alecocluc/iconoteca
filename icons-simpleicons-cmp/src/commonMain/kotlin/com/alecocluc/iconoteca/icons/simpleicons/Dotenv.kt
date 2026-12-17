package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dotenv: ImageVector
    get() {
        if (_Dotenv != null) {
            return _Dotenv!!
        }
        _Dotenv = ImageVector.Builder(
            name = "Dotenv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                horizontalLineToRelative(24f)
                close()
                moveTo(10.933f, 15.89f)
                horizontalLineTo(6.84f)
                verticalLineToRelative(5.52f)
                horizontalLineToRelative(4.198f)
                verticalLineToRelative(-0.93f)
                horizontalLineTo(7.955f)
                verticalLineToRelative(-1.503f)
                horizontalLineToRelative(2.77f)
                verticalLineToRelative(-0.93f)
                horizontalLineToRelative(-2.77f)
                verticalLineToRelative(-1.224f)
                horizontalLineToRelative(2.978f)
                verticalLineToRelative(-0.934f)
                close()
                moveToRelative(2.146f, 0f)
                horizontalLineToRelative(-1.084f)
                verticalLineToRelative(5.52f)
                horizontalLineToRelative(1.035f)
                verticalLineToRelative(-3.6f)
                lineToRelative(2.226f, 3.6f)
                horizontalLineToRelative(1.118f)
                verticalLineToRelative(-5.52f)
                horizontalLineToRelative(-1.036f)
                verticalLineToRelative(3.686f)
                lineToRelative(-2.259f, -3.687f)
                close()
                moveToRelative(5.117f, 0f)
                horizontalLineToRelative(-1.208f)
                lineToRelative(1.973f, 5.52f)
                horizontalLineToRelative(1.19f)
                lineToRelative(1.976f, -5.52f)
                horizontalLineToRelative(-1.182f)
                lineToRelative(-1.352f, 4.085f)
                lineToRelative(-1.397f, -4.086f)
                close()
                moveTo(5.4f, 19.68f)
                horizontalLineTo(3.72f)
                verticalLineToRelative(1.68f)
                horizontalLineTo(5.4f)
                verticalLineToRelative(-1.68f)
                close()
            }
        }.build()
        return _Dotenv!!
    }

@Suppress("ObjectPropertyName")
private var _Dotenv: ImageVector? = null
