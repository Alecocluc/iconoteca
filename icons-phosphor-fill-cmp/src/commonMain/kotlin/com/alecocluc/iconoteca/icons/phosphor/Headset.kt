package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Headset: ImageVector
    get() {
        if (_Headset != null) {
            return _Headset!!
        }
        _Headset = ImageVector.Builder(
            name = "Headset",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 128f)
                verticalLineToRelative(80f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, 40f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(56f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                horizontalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(144f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, -24f)
                horizontalLineToRelative(23.65f)
                arcTo(88f, 88f, 0f, false, false, 66f, 65.54f)
                arcTo(87.29f, 87.29f, 0f, false, false, 40.36f, 120f)
                horizontalLineTo(64f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineToRelative(40f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(128f)
                arcTo(104.11f, 104.11f, 0f, false, true, 201.89f, 54.66f)
                arcTo(103.41f, 103.41f, 0f, false, true, 232f, 128f)
                close()
            }
        }.build()
        return _Headset!!
    }

@Suppress("ObjectPropertyName")
private var _Headset: ImageVector? = null
