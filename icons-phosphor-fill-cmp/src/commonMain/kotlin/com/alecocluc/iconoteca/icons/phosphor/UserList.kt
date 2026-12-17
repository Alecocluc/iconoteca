package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UserList: ImageVector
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
                moveTo(144f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(152f)
                arcTo(8f, 8f, 0f, false, true, 144f, 80f)
                close()
                moveToRelative(104f, 40f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 48f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(109.29f, 142f)
                arcToRelative(48f, 48f, 0f, true, false, -58.58f, 0f)
                curveToRelative(-20.62f, 8.73f, -36.87f, 26.3f, -42.46f, 48f)
                arcTo(8f, 8f, 0f, false, false, 16f, 200f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, 7.75f, -10f)
                curveTo(146.16f, 168.29f, 129.91f, 150.72f, 109.29f, 142f)
                close()
            }
        }.build()
        return _UserList!!
    }

@Suppress("ObjectPropertyName")
private var _UserList: ImageVector? = null
