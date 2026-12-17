package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UmbrellaSimple: ImageVector
    get() {
        if (_UmbrellaSimple != null) {
            return _UmbrellaSimple!!
        }
        _UmbrellaSimple = ImageVector.Builder(
            name = "UmbrellaSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 127f)
                arcTo(108.44f, 108.44f, 0f, false, false, 54.46f, 56.69f)
                arcTo(107.53f, 107.53f, 0f, false, false, 20f, 127f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 13f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(60f)
                arcToRelative(28f, 28f, 0f, false, false, 56f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -13f)
                close()
                moveToRelative(-9f, 3.74f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, 1.3f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4.38f)
                arcToRelative(100.43f, 100.43f, 0f, false, true, 168.1f, -65f)
                arcToRelative(99.53f, 99.53f, 0f, false, true, 31.88f, 65f)
                arcTo(4f, 4f, 0f, false, true, 226.93f, 130.7f)
                close()
            }
        }.build()
        return _UmbrellaSimple!!
    }

@Suppress("ObjectPropertyName")
private var _UmbrellaSimple: ImageVector? = null
