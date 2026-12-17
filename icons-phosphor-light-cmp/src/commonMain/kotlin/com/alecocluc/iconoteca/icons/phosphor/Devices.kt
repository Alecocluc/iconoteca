package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Devices: ImageVector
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
                moveTo(224f, 74f)
                horizontalLineTo(206f)
                verticalLineTo(64f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(40f)
                arcTo(22f, 22f, 0f, false, false, 18f, 64f)
                verticalLineToRelative(96f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(154f)
                verticalLineToRelative(10f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineToRelative(48f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(96f)
                arcTo(22f, 22f, 0f, false, false, 224f, 74f)
                close()
                moveTo(40f, 170f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(64f)
                arcTo(10f, 10f, 0f, false, true, 40f, 54f)
                horizontalLineTo(184f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(74f)
                horizontalLineTo(176f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, 22f)
                verticalLineToRelative(74f)
                close()
                moveToRelative(194f, 22f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(176f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(96f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(48f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                close()
                moveTo(134f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 134f, 208f)
                close()
                moveToRelative(80f, -96f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(16f)
                arcTo(6f, 6f, 0f, false, true, 214f, 112f)
                close()
            }
        }.build()
        return _Devices!!
    }

@Suppress("ObjectPropertyName")
private var _Devices: ImageVector? = null
