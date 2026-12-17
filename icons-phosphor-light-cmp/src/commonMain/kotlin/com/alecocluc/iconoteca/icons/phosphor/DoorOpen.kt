package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DoorOpen: ImageVector
    get() {
        if (_DoorOpen != null) {
            return _DoorOpen!!
        }
        _DoorOpen = ImageVector.Builder(
            name = "DoorOpen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 218f)
                horizontalLineTo(206f)
                verticalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 40f)
                verticalLineTo(218f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(194f, 40f)
                verticalLineTo(218f)
                horizontalLineTo(174f)
                verticalLineTo(40f)
                arcToRelative(14.71f, 14.71f, 0f, false, false, -0.16f, -2f)
                horizontalLineTo(192f)
                arcTo(2f, 2f, 0f, false, true, 194f, 40f)
                close()
                moveTo(62f, 40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(218f)
                horizontalLineTo(62f)
                close()
                moveToRelative(82f, 92f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 144f, 132f)
                close()
            }
        }.build()
        return _DoorOpen!!
    }

@Suppress("ObjectPropertyName")
private var _DoorOpen: ImageVector? = null
