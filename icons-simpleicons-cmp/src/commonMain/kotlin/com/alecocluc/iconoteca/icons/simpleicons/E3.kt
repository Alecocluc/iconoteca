package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.E3: ImageVector
    get() {
        if (_E3 != null) {
            return _E3!!
        }
        _E3 = ImageVector.Builder(
            name = "E3",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.0676f, 16.5185f)
                horizontalLineTo(4.7723f)
                verticalLineToRelative(-2.6738f)
                horizontalLineToRelative(6.2615f)
                verticalLineToRelative(-3.757f)
                horizontalLineTo(4.7723f)
                verticalLineToRelative(-2.64f)
                horizontalLineToRelative(6.2615f)
                verticalLineTo(3.691f)
                horizontalLineTo(0f)
                verticalLineToRelative(16.6184f)
                horizontalLineToRelative(14.1476f)
                curveToRelative(0f, -0.0339f, -2.7754f, -0.7108f, -3.08f, -3.7908f)
                close()
                moveToRelative(10.12f, -6.3969f)
                curveToRelative(1.8954f, 1.2862f, 2.8769f, 2.5385f, 2.8092f, 5.1108f)
                curveToRelative(-0.0677f, 2.6738f, -2.7754f, 5.043f, -5.72f, 5.043f)
                curveToRelative(-2.0984f, 0f, -4.7723f, -0.9477f, -5.7876f, -3.7569f)
                lineToRelative(3.4861f, -1.5569f)
                curveToRelative(0.4738f, 0.88f, 1.1508f, 1.557f, 2.2f, 1.557f)
                curveToRelative(1.1507f, 0f, 1.9969f, -0.88f, 2.0984f, -1.997f)
                curveToRelative(0.0339f, -0.2708f, -0.1353f, -2.2338f, -2.0984f, -2.3015f)
                lineToRelative(-2.2f, -0.237f)
                lineToRelative(2.8092f, -4.5353f)
                horizontalLineToRelative(-6.3292f)
                verticalLineToRelative(-3.757f)
                horizontalLineToRelative(11.5415f)
                close()
            }
        }.build()
        return _E3!!
    }

@Suppress("ObjectPropertyName")
private var _E3: ImageVector? = null
