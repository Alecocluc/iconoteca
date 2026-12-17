package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CallBell: ImageVector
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
                moveTo(24f, 180f)
                horizontalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(220f)
                verticalLineTo(152f)
                arcToRelative(92.11f, 92.11f, 0f, false, false, -88f, -91.91f)
                verticalLineTo(36f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(20f)
                verticalLineTo(60.09f)
                arcTo(92.11f, 92.11f, 0f, false, false, 36f, 152f)
                verticalLineToRelative(20f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(20f, -28f)
                arcToRelative(84f, 84f, 0f, false, true, 168f, 0f)
                verticalLineToRelative(20f)
                horizontalLineTo(44f)
                close()
                moveToRelative(192f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(232f)
                arcTo(4f, 4f, 0f, false, true, 236f, 208f)
                close()
            }
        }.build()
        return _CallBell!!
    }

@Suppress("ObjectPropertyName")
private var _CallBell: ImageVector? = null
