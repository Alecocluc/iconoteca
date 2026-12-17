package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Devices: ImageVector
    get() {
        if (_Devices != null) {
            return _Devices!!
        }
        _Devices = ImageVector.Builder(
            name = "Devices",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 76f)
                horizontalLineTo(204f)
                verticalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 64f)
                verticalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(156f)
                verticalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(96f)
                arcTo(20f, 20f, 0f, false, false, 224f, 76f)
                close()
                moveTo(40f, 172f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 40f, 52f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(76f)
                horizontalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(76f)
                close()
                moveToRelative(196f, 20f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveTo(132f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, true, 132f, 208f)
                close()
                moveToRelative(80f, -96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(16f)
                arcTo(4f, 4f, 0f, false, true, 212f, 112f)
                close()
            }
        }.build()
        return _Devices!!
    }

@Suppress("ObjectPropertyName")
private var _Devices: ImageVector? = null
