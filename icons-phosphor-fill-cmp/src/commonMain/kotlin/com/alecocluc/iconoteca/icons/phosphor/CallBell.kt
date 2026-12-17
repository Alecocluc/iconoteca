package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CallBell: ImageVector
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
                moveTo(16f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(8f)
                verticalLineTo(152f)
                arcToRelative(96.12f, 96.12f, 0f, false, true, 88f, -95.66f)
                verticalLineTo(40f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                verticalLineTo(56.34f)
                arcTo(96.12f, 96.12f, 0f, false, true, 224f, 152f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(24f)
                arcTo(8f, 8f, 0f, false, true, 16f, 176f)
                close()
                moveToRelative(216f, 24f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _CallBell!!
    }

@Suppress("ObjectPropertyName")
private var _CallBell: ImageVector? = null
