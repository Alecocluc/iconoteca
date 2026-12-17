package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Export: ImageVector
    get() {
        if (_Export != null) {
            return _Export!!
        }
        _Export = ImageVector.Builder(
            name = "Export",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 112f)
                verticalLineToRelative(96f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(56f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(112f)
                arcTo(14f, 14f, 0f, false, true, 56f, 98f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(112f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(24f)
                arcTo(14f, 14f, 0f, false, true, 214f, 112f)
                close()
                moveTo(92.24f, 68.24f)
                lineTo(122f, 38.49f)
                verticalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(38.49f)
                lineToRelative(29.76f, 29.75f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, -8.48f)
                lineToRelative(-40f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _Export!!
    }

@Suppress("ObjectPropertyName")
private var _Export: ImageVector? = null
