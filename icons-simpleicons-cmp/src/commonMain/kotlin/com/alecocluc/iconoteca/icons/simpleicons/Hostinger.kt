package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hostinger: ImageVector
    get() {
        if (_Hostinger != null) {
            return _Hostinger!!
        }
        _Hostinger = ImageVector.Builder(
            name = "Hostinger",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.415f, 0f)
                verticalLineToRelative(7.16f)
                lineToRelative(5.785f, 3.384f)
                verticalLineTo(2.949f)
                lineTo(16.415f, 0f)
                close()
                moveTo(1.8f, 0f)
                verticalLineToRelative(11.237f)
                horizontalLineToRelative(18.815f)
                lineTo(14.89f, 8.09f)
                lineToRelative(-7.457f, -0.003f)
                verticalLineTo(3.024f)
                lineTo(1.8f, 0f)
                close()
                moveToRelative(14.615f, 20.894f)
                verticalLineToRelative(-5.019f)
                lineToRelative(-7.514f, -0.005f)
                curveToRelative(0.007f, 0.033f, -5.82f, -3.197f, -5.82f, -3.197f)
                lineToRelative(19.119f, 0.091f)
                verticalLineTo(24f)
                lineToRelative(-5.785f, -3.106f)
                close()
                moveTo(1.8f, 13.551f)
                verticalLineToRelative(7.343f)
                lineToRelative(5.633f, 2.949f)
                verticalLineToRelative(-6.988f)
                lineTo(1.8f, 13.551f)
                close()
            }
        }.build()
        return _Hostinger!!
    }

@Suppress("ObjectPropertyName")
private var _Hostinger: ImageVector? = null
