package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Headset: ImageVector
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
                moveTo(201.89f, 54.66f)
                arcTo(103.43f, 103.43f, 0f, false, false, 128.79f, 24f)
                horizontalLineTo(128f)
                arcTo(104f, 104f, 0f, false, false, 24f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(64f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(144f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(40.36f)
                arcTo(88.12f, 88.12f, 0f, false, true, 190.54f, 65.93f)
                arcTo(87.39f, 87.39f, 0f, false, true, 215.65f, 120f)
                horizontalLineTo(192f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineToRelative(40f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineToRelative(24f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(56f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                verticalLineTo(128f)
                arcTo(103.41f, 103.41f, 0f, false, false, 201.89f, 54.66f)
                close()
                moveTo(64f, 136f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(136f)
                close()
                moveToRelative(128f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(56f)
                close()
            }
        }.build()
        return _Headset!!
    }

@Suppress("ObjectPropertyName")
private var _Headset: ImageVector? = null
