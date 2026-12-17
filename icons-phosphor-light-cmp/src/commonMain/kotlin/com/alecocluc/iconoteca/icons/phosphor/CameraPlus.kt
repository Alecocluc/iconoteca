package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CameraPlus: ImageVector
    get() {
        if (_CameraPlus != null) {
            return _CameraPlus!!
        }
        _CameraPlus = ImageVector.Builder(
            name = "CameraPlus",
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
                moveToRelative(-52f, -56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(134f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(142f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(26f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(26f)
                horizontalLineToRelative(26f)
                arcTo(6f, 6f, 0f, false, true, 166f, 136f)
                close()
            }
        }.build()
        return _CameraPlus!!
    }

@Suppress("ObjectPropertyName")
private var _CameraPlus: ImageVector? = null
