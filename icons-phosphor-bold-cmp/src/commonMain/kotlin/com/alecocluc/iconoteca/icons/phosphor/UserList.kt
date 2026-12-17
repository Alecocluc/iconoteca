package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserList: ImageVector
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
                moveTo(152f, 80f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(164f)
                arcTo(12f, 12f, 0f, false, true, 152f, 80f)
                close()
                moveToRelative(92f, 36f)
                horizontalLineTo(164f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 48f)
                horizontalLineTo(188f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-88.38f, 25f)
                arcToRelative(12f, 12f, 0f, true, true, -23.24f, 6f)
                curveToRelative(-5.72f, -22.23f, -28.24f, -39f, -52.38f, -39f)
                reflectiveCurveToRelative(-46.66f, 16.76f, -52.38f, 39f)
                arcToRelative(12f, 12f, 0f, true, true, -23.24f, -6f)
                curveToRelative(5.38f, -20.9f, 20.09f, -38.16f, 39.11f, -48f)
                arcToRelative(52f, 52f, 0f, true, true, 73f, 0f)
                curveTo(135.53f, 150.85f, 150.24f, 168.11f, 155.62f, 189f)
                close()
                moveTo(80f, 132f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 80f, 132f)
                close()
            }
        }.build()
        return _UserList!!
    }

@Suppress("ObjectPropertyName")
private var _UserList: ImageVector? = null
