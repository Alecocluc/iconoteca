package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Radio: ImageVector
    get() {
        if (_Radio != null) {
            return _Radio!!
        }
        _Radio = ImageVector.Builder(
            name = "Radio",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(102f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(96f)
                arcTo(6f, 6f, 0f, false, true, 102f, 112f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(230f, 88f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 4.28f, -5.75f)
                lineToRelative(160f, -48f)
                arcToRelative(6f, 6f, 0f, false, true, 3.44f, 11.5f)
                lineTo(72.88f, 74f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 88f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(38f)
                verticalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
                moveToRelative(-20f, 56f)
                arcToRelative(38f, 38f, 0f, true, true, -38f, -38f)
                arcTo(38f, 38f, 0f, false, true, 198f, 144f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(26f, 26f, 0f, true, false, -26f, 26f)
                arcTo(26f, 26f, 0f, false, false, 186f, 144f)
                close()
            }
        }.build()
        return _Radio!!
    }

@Suppress("ObjectPropertyName")
private var _Radio: ImageVector? = null
