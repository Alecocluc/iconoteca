package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Headset: ImageVector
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
                moveTo(200.47f, 56.07f)
                arcTo(101.37f, 101.37f, 0f, false, false, 128.77f, 26f)
                horizontalLineTo(128f)
                arcTo(102f, 102f, 0f, false, false, 26f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(64f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(144f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(38.2f)
                arcTo(90f, 90f, 0f, false, true, 128f, 38f)
                horizontalLineToRelative(0.68f)
                arcToRelative(89.71f, 89.71f, 0f, false, true, 89.13f, 84f)
                horizontalLineTo(192f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, 22f)
                verticalLineToRelative(40f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(2f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, 26f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(56f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, -38f)
                verticalLineTo(128f)
                arcTo(101.44f, 101.44f, 0f, false, false, 200.47f, 56.07f)
                close()
                moveTo(64f, 134f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineToRelative(40f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(48f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(134f)
                close()
                moveToRelative(118f, 50f)
                verticalLineTo(144f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(60f)
                horizontalLineTo(192f)
                arcTo(10f, 10f, 0f, false, true, 182f, 184f)
                close()
            }
        }.build()
        return _Headset!!
    }

@Suppress("ObjectPropertyName")
private var _Headset: ImageVector? = null
