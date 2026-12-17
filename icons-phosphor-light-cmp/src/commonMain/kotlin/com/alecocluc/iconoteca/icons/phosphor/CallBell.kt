package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CallBell: ImageVector
    get() {
        if (_CallBell != null) {
            return _CallBell!!
        }
        _CallBell = ImageVector.Builder(
            name = "CallBell",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 182f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(222f)
                verticalLineTo(152f)
                arcToRelative(94.1f, 94.1f, 0f, false, false, -88f, -93.8f)
                verticalLineTo(38f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(18f)
                verticalLineTo(58.2f)
                arcTo(94.1f, 94.1f, 0f, false, false, 34f, 152f)
                verticalLineToRelative(18f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(22f, -30f)
                arcToRelative(82f, 82f, 0f, false, true, 164f, 0f)
                verticalLineToRelative(18f)
                horizontalLineTo(46f)
                close()
                moveToRelative(192f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(232f)
                arcTo(6f, 6f, 0f, false, true, 238f, 208f)
                close()
            }
        }.build()
        return _CallBell!!
    }

@Suppress("ObjectPropertyName")
private var _CallBell: ImageVector? = null
