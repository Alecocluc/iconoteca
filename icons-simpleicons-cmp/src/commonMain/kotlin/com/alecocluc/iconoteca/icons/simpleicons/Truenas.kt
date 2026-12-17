package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Truenas: ImageVector
    get() {
        if (_Truenas != null) {
            return _Truenas!!
        }
        _Truenas = ImageVector.Builder(
            name = "Truenas",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 10.049f)
                verticalLineToRelative(5.114f)
                lineToRelative(-10.949f, 6.324f)
                verticalLineToRelative(-5.114f)
                lineTo(24f, 10.049f)
                close()
                moveToRelative(-24f, 0f)
                verticalLineToRelative(5.114f)
                lineToRelative(10.956f, 6.324f)
                verticalLineToRelative(-5.114f)
                lineTo(0f, 10.049f)
                close()
                moveToRelative(12.004f, -0.605f)
                lineToRelative(-4.433f, 2.559f)
                lineToRelative(4.433f, 2.559f)
                lineToRelative(4.429f, -2.559f)
                lineToRelative(-4.429f, -2.559f)
                close()
                moveToRelative(10.952f, -1.207f)
                lineToRelative(-9.905f, -5.723f)
                verticalLineToRelative(5.118f)
                lineToRelative(5.473f, 3.164f)
                lineToRelative(4.432f, -2.559f)
                close()
                moveToRelative(-12f, -0.605f)
                verticalLineTo(2.513f)
                lineTo(1.044f, 8.236f)
                lineToRelative(4.432f, 2.555f)
                lineToRelative(5.48f, -3.159f)
                close()
            }
        }.build()
        return _Truenas!!
    }

@Suppress("ObjectPropertyName")
private var _Truenas: ImageVector? = null
