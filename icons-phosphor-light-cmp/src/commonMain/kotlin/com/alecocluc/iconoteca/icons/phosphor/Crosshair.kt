package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Crosshair: ImageVector
    get() {
        if (_Crosshair != null) {
            return _Crosshair!!
        }
        _Crosshair = ImageVector.Builder(
            name = "Crosshair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 122f)
                horizontalLineTo(221.8f)
                arcTo(94.13f, 94.13f, 0f, false, false, 134f, 34.2f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(34.2f)
                arcTo(94.13f, 94.13f, 0f, false, false, 34.2f, 122f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(34.2f)
                arcTo(94.13f, 94.13f, 0f, false, false, 122f, 221.8f)
                verticalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(221.8f)
                arcTo(94.13f, 94.13f, 0f, false, false, 221.8f, 134f)
                horizontalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-98f, 87.76f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(9.76f)
                arcTo(82.09f, 82.09f, 0f, false, true, 46.24f, 134f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(46.24f)
                arcTo(82.09f, 82.09f, 0f, false, true, 122f, 46.24f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(46.24f)
                arcTo(82.09f, 82.09f, 0f, false, true, 209.76f, 122f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(9.76f)
                arcTo(82.09f, 82.09f, 0f, false, true, 134f, 209.76f)
                close()
                moveTo(128f, 90f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 128f, 90f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 128f, 154f)
                close()
            }
        }.build()
        return _Crosshair!!
    }

@Suppress("ObjectPropertyName")
private var _Crosshair: ImageVector? = null
