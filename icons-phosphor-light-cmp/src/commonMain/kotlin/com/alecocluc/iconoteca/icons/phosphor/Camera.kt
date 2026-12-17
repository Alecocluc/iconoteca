package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Camera: ImageVector
    get() {
        if (_Camera != null) {
            return _Camera!!
        }
        _Camera = ImageVector.Builder(
            name = "Camera",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 58f)
                horizontalLineTo(179.21f)
                lineTo(165f, 36.67f)
                arcTo(6f, 6f, 0f, false, false, 160f, 34f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, -5f, 2.67f)
                lineTo(76.78f, 58f)
                horizontalLineTo(48f)
                arcTo(22f, 22f, 0f, false, false, 26f, 80f)
                verticalLineTo(192f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(208f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(80f)
                arcTo(22f, 22f, 0f, false, false, 208f, 58f)
                close()
                moveToRelative(10f, 134f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(48f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(80f)
                arcTo(10f, 10f, 0f, false, true, 48f, 70f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 5f, -2.67f)
                lineTo(99.21f, 46f)
                horizontalLineToRelative(57.57f)
                lineTo(171f, 67.33f)
                arcTo(6f, 6f, 0f, false, false, 176f, 70f)
                horizontalLineToRelative(32f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                close()
                moveTo(128f, 90f)
                arcToRelative(42f, 42f, 0f, true, false, 42f, 42f)
                arcTo(42f, 42f, 0f, false, false, 128f, 90f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(30f, 30f, 0f, true, true, 30f, -30f)
                arcTo(30f, 30f, 0f, false, true, 128f, 162f)
                close()
            }
        }.build()
        return _Camera!!
    }

@Suppress("ObjectPropertyName")
private var _Camera: ImageVector? = null
