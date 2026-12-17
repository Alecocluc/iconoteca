package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nederlandsespoorwegen: ImageVector
    get() {
        if (_Nederlandsespoorwegen != null) {
            return _Nederlandsespoorwegen!!
        }
        _Nederlandsespoorwegen = ImageVector.Builder(
            name = "Nederlandsespoorwegen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.494f, 11.812f)
                arcToRelative(2.602f, 2.602f, 0f, false, false, -1.835f, -0.751f)
                horizontalLineTo(3.576f)
                lineTo(5.46f, 9.184f)
                horizontalLineToRelative(4.753f)
                arcToRelative(0.757f, 0.757f, 0f, false, true, 0.516f, 0.234f)
                lineToRelative(2.777f, 2.77f)
                arcToRelative(2.602f, 2.602f, 0f, false, false, 1.835f, 0.75f)
                horizontalLineToRelative(5.084f)
                lineToRelative(-1.884f, 1.878f)
                horizontalLineToRelative(-4.752f)
                arcToRelative(0.757f, 0.757f, 0f, false, true, -0.516f, -0.235f)
                close()
                moveToRelative(1.459f, 4.083f)
                arcToRelative(2.863f, 2.863f, 0f, false, false, 1.835f, 0.798f)
                horizontalLineToRelative(5.506f)
                lineTo(24f, 12f)
                lineToRelative(-4.706f, -4.694f)
                horizontalLineTo(16.66f)
                lineToRelative(3.764f, 3.755f)
                horizontalLineToRelative(-5.082f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, -0.516f, -0.188f)
                lineToRelative(-2.778f, -2.769f)
                arcToRelative(2.863f, 2.863f, 0f, false, false, -1.835f, -0.798f)
                horizontalLineTo(4.706f)
                lineTo(0f, 12f)
                lineToRelative(4.706f, 4.693f)
                horizontalLineTo(7.34f)
                lineTo(3.577f, 12.94f)
                horizontalLineToRelative(5.082f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, 0.516f, 0.187f)
                close()
            }
        }.build()
        return _Nederlandsespoorwegen!!
    }

@Suppress("ObjectPropertyName")
private var _Nederlandsespoorwegen: ImageVector? = null
