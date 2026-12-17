package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsBasketball: ImageVector
    get() {
        if (_SportsBasketball != null) {
            return _SportsBasketball!!
        }
        _SportsBasketball = ImageVector.Builder(
            name = "SportsBasketball",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.09f, 11f)
                horizontalLineToRelative(4.86f)
                arcToRelative(9.951f, 9.951f, 0f, false, false, -1.54f, -4.4f)
                arcToRelative(5.987f, 5.987f, 0f, false, false, -3.32f, 4.4f)
                close()
                moveTo(6.91f, 11f)
                arcToRelative(5.987f, 5.987f, 0f, false, false, -3.32f, -4.4f)
                arcTo(9.951f, 9.951f, 0f, false, false, 2.05f, 11f)
                horizontalLineToRelative(4.86f)
                close()
                moveToRelative(8.16f, 0f)
                arcToRelative(7.994f, 7.994f, 0f, false, true, 4.06f, -6f)
                arcTo(9.969f, 9.969f, 0f, false, false, 13f, 2.05f)
                verticalLineTo(11f)
                horizontalLineToRelative(2.07f)
                close()
                moveToRelative(-6.14f, 0f)
                horizontalLineTo(11f)
                verticalLineTo(2.05f)
                arcTo(9.943f, 9.943f, 0f, false, false, 4.87f, 5f)
                arcToRelative(7.994f, 7.994f, 0f, false, true, 4.06f, 6f)
                close()
                moveToRelative(6.14f, 2f)
                horizontalLineTo(13f)
                verticalLineToRelative(8.95f)
                arcTo(9.943f, 9.943f, 0f, false, false, 19.13f, 19f)
                arcToRelative(7.994f, 7.994f, 0f, false, true, -4.06f, -6f)
                close()
                moveTo(3.59f, 17.4f)
                arcTo(6.029f, 6.029f, 0f, false, false, 6.91f, 13f)
                horizontalLineTo(2.05f)
                curveToRelative(0.16f, 1.61f, 0.71f, 3.11f, 1.54f, 4.4f)
                close()
                moveToRelative(13.5f, -4.4f)
                arcToRelative(5.987f, 5.987f, 0f, false, false, 3.32f, 4.4f)
                arcToRelative(9.951f, 9.951f, 0f, false, false, 1.54f, -4.4f)
                horizontalLineToRelative(-4.86f)
                close()
                moveToRelative(-8.16f, 0f)
                arcToRelative(7.994f, 7.994f, 0f, false, true, -4.06f, 6f)
                arcTo(9.969f, 9.969f, 0f, false, false, 11f, 21.95f)
                verticalLineTo(13f)
                horizontalLineTo(8.93f)
                close()
            }
        }.build()
        return _SportsBasketball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsBasketball: ImageVector? = null
