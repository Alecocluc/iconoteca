package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CallBell: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 152f)
                verticalLineToRelative(24f)
                horizontalLineTo(40f)
                verticalLineTo(152f)
                arcToRelative(88f, 88f, 0f, false, true, 176f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 184f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineToRelative(-8f)
                verticalLineTo(152f)
                arcToRelative(96.12f, 96.12f, 0f, false, false, -88f, -95.66f)
                verticalLineTo(40f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineTo(56.34f)
                arcTo(96.12f, 96.12f, 0f, false, false, 32f, 152f)
                verticalLineToRelative(16f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(24f, -32f)
                arcToRelative(80f, 80f, 0f, false, true, 160f, 0f)
                verticalLineToRelative(16f)
                horizontalLineTo(48f)
                close()
                moveToRelative(192f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(232f)
                arcTo(8f, 8f, 0f, false, true, 240f, 208f)
                close()
            }
        }.build()
        return _CallBell!!
    }

@Suppress("ObjectPropertyName")
private var _CallBell: ImageVector? = null
