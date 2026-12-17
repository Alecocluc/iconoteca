package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bluetooth: ImageVector
    get() {
        if (_Bluetooth != null) {
            return _Bluetooth!!
        }
        _Bluetooth = ImageVector.Builder(
            name = "Bluetooth",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(6.76f, 0f, 3.1484f, 2.4895f, 3.1484f, 12f)
                reflectiveCurveTo(6.76f, 24f, 12f, 24f)
                curveToRelative(5.24f, 0f, 8.8516f, -2.4895f, 8.8516f, -12f)
                reflectiveCurveTo(17.24f, 0f, 12f, 0f)
                close()
                moveToRelative(-0.7773f, 1.6816f)
                lineToRelative(6.2148f, 6.2149f)
                lineTo(13.334f, 12f)
                lineToRelative(4.1035f, 4.1035f)
                lineToRelative(-6.2148f, 6.2149f)
                verticalLineTo(14.125f)
                lineToRelative(-3.418f, 3.42f)
                lineToRelative(-1.2422f, -1.2442f)
                lineTo(10.8515f, 12f)
                lineToRelative(-4.289f, -4.3008f)
                lineToRelative(1.2422f, -1.2441f)
                lineToRelative(3.418f, 3.4199f)
                verticalLineTo(1.6816f)
                close()
                moveToRelative(1.748f, 4.2442f)
                verticalLineToRelative(3.9687f)
                lineToRelative(1.9844f, -1.9843f)
                lineToRelative(-1.9844f, -1.9844f)
                close()
                moveToRelative(0f, 8.1816f)
                verticalLineToRelative(3.9668f)
                lineToRelative(1.9844f, -1.9844f)
                lineToRelative(-1.9844f, -1.9824f)
                close()
            }
        }.build()
        return _Bluetooth!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth: ImageVector? = null
