package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Picpay: ImageVector
    get() {
        if (_Picpay != null) {
            return _Picpay!!
        }
        _Picpay = ImageVector.Builder(
            name = "Picpay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.463f, 1.587f)
                verticalLineToRelative(7.537f)
                horizontalLineTo(24f)
                verticalLineTo(1.587f)
                close()
                moveToRelative(1.256f, 1.256f)
                horizontalLineToRelative(5.025f)
                verticalLineToRelative(5.025f)
                horizontalLineToRelative(-5.025f)
                close()
                moveToRelative(1.256f, 1.256f)
                verticalLineToRelative(2.513f)
                horizontalLineToRelative(2.513f)
                verticalLineTo(4.099f)
                close()
                moveTo(3.77f, 5.355f)
                verticalLineTo(8.53f)
                horizontalLineToRelative(3.376f)
                curveToRelative(2.142f, 0f, 3.358f, 1.04f, 3.358f, 2.939f)
                curveToRelative(0f, 1.947f, -1.216f, 3.011f, -3.358f, 3.011f)
                horizontalLineTo(3.769f)
                verticalLineTo(8.53f)
                horizontalLineTo(0f)
                verticalLineToRelative(13.884f)
                horizontalLineToRelative(3.769f)
                verticalLineToRelative(-4.76f)
                horizontalLineToRelative(3.57f)
                curveToRelative(4.333f, 0f, 6.815f, -2.352f, 6.815f, -6.32f)
                curveToRelative(0f, -3.771f, -2.482f, -5.978f, -6.814f, -5.978f)
                close()
            }
        }.build()
        return _Picpay!!
    }

@Suppress("ObjectPropertyName")
private var _Picpay: ImageVector? = null
