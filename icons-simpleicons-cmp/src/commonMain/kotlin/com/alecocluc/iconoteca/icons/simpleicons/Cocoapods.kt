package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cocoapods: ImageVector
    get() {
        if (_Cocoapods != null) {
            return _Cocoapods!!
        }
        _Cocoapods = ImageVector.Builder(
            name = "Cocoapods",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.812f, 17.176f)
                curveToRelative(-2.968f, 0f, -4.956f, -2.308f, -4.956f, -5.176f)
                curveToRelative(0f, -2.705f, 1.776f, -5.176f, 4.91f, -5.176f)
                curveToRelative(2.407f, 0f, 3.856f, 1.445f, 4.207f, 3.357f)
                horizontalLineToRelative(3.95f)
                curveTo(16.479f, 6.427f, 13.51f, 3.42f, 8.718f, 3.42f)
                curveTo(3.131f, 3.42f, 0f, 7.523f, 0f, 12f)
                curveToRelative(0f, 4.57f, 3.295f, 8.58f, 8.766f, 8.58f)
                curveToRelative(4.58f, 0f, 7.549f, -2.822f, 8.18f, -6.272f)
                horizontalLineToRelative(-4.02f)
                curveToRelative(-0.467f, 1.609f, -1.916f, 2.868f, -4.114f, 2.868f)
                close()
                moveTo(24f, 12.068f)
                lineToRelative(-3.466f, 8.055f)
                lineToRelative(-2.38f, -1.022f)
                lineToRelative(2.992f, -7.055f)
                lineToRelative(-3.01f, -7.096f)
                lineToRelative(2.433f, -1.042f)
                close()
            }
        }.build()
        return _Cocoapods!!
    }

@Suppress("ObjectPropertyName")
private var _Cocoapods: ImageVector? = null
