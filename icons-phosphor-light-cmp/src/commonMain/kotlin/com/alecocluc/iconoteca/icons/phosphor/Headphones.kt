package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Headphones: ImageVector
    get() {
        if (_Headphones != null) {
            return _Headphones!!
        }
        _Headphones = ImageVector.Builder(
            name = "Headphones",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200.47f, 64.07f)
                arcTo(101.37f, 101.37f, 0f, false, false, 128.77f, 34f)
                horizontalLineTo(128f)
                arcTo(102f, 102f, 0f, false, false, 26f, 136f)
                verticalLineToRelative(56f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(64f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(152f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(38.2f)
                arcTo(90.12f, 90.12f, 0f, false, true, 192f, 72.52f)
                arcTo(89.41f, 89.41f, 0f, false, true, 217.81f, 130f)
                horizontalLineTo(192f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, 22f)
                verticalLineToRelative(40f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineToRelative(16f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(136f)
                arcTo(101.44f, 101.44f, 0f, false, false, 200.47f, 64.07f)
                close()
                moveTo(64f, 142f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineToRelative(40f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(48f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(142f)
                close()
                moveToRelative(154f, 50f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(192f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(152f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(26f)
                close()
            }
        }.build()
        return _Headphones!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones: ImageVector? = null
