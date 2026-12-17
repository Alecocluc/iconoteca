package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Upcloud: ImageVector
    get() {
        if (_Upcloud != null) {
            return _Upcloud!!
        }
        _Upcloud = ImageVector.Builder(
            name = "Upcloud",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.1155f, 12.9964f)
                arcToRelative(1.8845f, 1.8845f, 0f, true, true, 0f, 3.769f)
                horizontalLineTo(8.6643f)
                verticalLineTo(11.87f)
                horizontalLineToRelative(0.888f)
                verticalLineToRelative(4.0072f)
                horizontalLineToRelative(12.5849f)
                arcToRelative(1.0078f, 1.0078f, 0f, false, false, 0.9964f, -0.9964f)
                arcToRelative(1.0317f, 1.0317f, 0f, false, false, -1.0397f, -0.9964f)
                horizontalLineTo(10.397f)
                verticalLineToRelative(-0.888f)
                close()
                moveToRelative(-8.6859f, -5.7617f)
                horizontalLineTo(8.6643f)
                verticalLineToRelative(1.9927f)
                horizontalLineToRelative(0.888f)
                verticalLineTo(8.1011f)
                horizontalLineToRelative(3.899f)
                arcToRelative(1.0078f, 1.0078f, 0f, false, true, 0.9964f, 0.9964f)
                arcToRelative(1.0653f, 1.0653f, 0f, false, true, -1.018f, 1.0397f)
                horizontalLineTo(1.8845f)
                arcToRelative(1.8845f, 1.8845f, 0f, true, false, 0f, 3.769f)
                horizontalLineToRelative(5.8917f)
                verticalLineToRelative(-0.8881f)
                horizontalLineTo(1.8845f)
                arcToRelative(0.9964f, 0.9964f, 0f, false, true, 0f, -1.9928f)
                horizontalLineToRelative(11.5668f)
                arcToRelative(1.8999f, 1.8999f, 0f, false, false, 1.8844f, -1.8845f)
                arcToRelative(1.9375f, 1.9375f, 0f, false, false, -1.9061f, -1.9061f)
                close()
            }
        }.build()
        return _Upcloud!!
    }

@Suppress("ObjectPropertyName")
private var _Upcloud: ImageVector? = null
