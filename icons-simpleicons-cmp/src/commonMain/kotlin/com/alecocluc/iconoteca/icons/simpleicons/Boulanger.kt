package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Boulanger: ImageVector
    get() {
        if (_Boulanger != null) {
            return _Boulanger!!
        }
        _Boulanger = ImageVector.Builder(
            name = "Boulanger",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.405f, 3.612f)
                verticalLineToRelative(3.5777f)
                horizontalLineToRelative(5.6616f)
                curveToRelative(2.987f, 0.0347f, 5.3836f, 2.4311f, 5.3836f, 5.4181f)
                curveToRelative(-0.0347f, 2.987f, -2.4313f, 5.3834f, -5.3836f, 5.4181f)
                horizontalLineToRelative(-3.1259f)
                curveToRelative(-2.987f, 0f, -5.4181f, -2.431f, -5.4181f, -5.418f)
                verticalLineTo(8.4052f)
                curveToRelative(0f, -2.084f, 1.1458f, -3.8903f, 2.8824f, -4.7933f)
                close()
                curveTo(3.7856f, 3.612f, 0f, 7.3975f, 0f, 12.017f)
                curveToRelative(0f, 4.6194f, 3.7162f, 8.371f, 8.3704f, 8.371f)
                horizontalLineToRelative(7.2592f)
                curveTo(20.249f, 20.388f, 24f, 16.6711f, 24f, 12.017f)
                curveToRelative(0f, -4.6542f, -3.6815f, -8.405f, -8.3704f, -8.405f)
                close()
                moveToRelative(0.0353f, 6.4255f)
                verticalLineToRelative(2.5357f)
                curveToRelative(0f, 1.3893f, 1.1457f, 2.535f, 2.535f, 2.535f)
                horizontalLineToRelative(3.0222f)
                curveToRelative(1.3893f, 0f, 2.535f, -1.1457f, 2.535f, -2.535f)
                curveToRelative(0f, -1.3893f, -1.111f, -2.5357f, -2.535f, -2.5357f)
                close()
            }
        }.build()
        return _Boulanger!!
    }

@Suppress("ObjectPropertyName")
private var _Boulanger: ImageVector? = null
