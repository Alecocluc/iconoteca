package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserList: ImageVector
    get() {
        if (_UserList != null) {
            return _UserList!!
        }
        _UserList = ImageVector.Builder(
            name = "UserList",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(146f, 80f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(152f)
                arcTo(6f, 6f, 0f, false, true, 146f, 80f)
                close()
                moveToRelative(102f, 42f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 48f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-98.19f, 20.5f)
                arcToRelative(6f, 6f, 0f, true, true, -11.62f, 3f)
                curveTo(131.7f, 168.29f, 107.23f, 150f, 80f, 150f)
                reflectiveCurveToRelative(-51.7f, 18.29f, -58.19f, 43.49f)
                arcToRelative(6f, 6f, 0f, true, true, -11.62f, -3f)
                curveToRelative(5.74f, -22.28f, 23f, -40.07f, 44.67f, -48f)
                arcToRelative(46f, 46f, 0f, true, true, 50.28f, 0f)
                curveTo(126.79f, 150.43f, 144.08f, 168.22f, 149.81f, 190.5f)
                close()
                moveTo(80f, 138f)
                arcToRelative(34f, 34f, 0f, true, false, -34f, -34f)
                arcTo(34f, 34f, 0f, false, false, 80f, 138f)
                close()
            }
        }.build()
        return _UserList!!
    }

@Suppress("ObjectPropertyName")
private var _UserList: ImageVector? = null
