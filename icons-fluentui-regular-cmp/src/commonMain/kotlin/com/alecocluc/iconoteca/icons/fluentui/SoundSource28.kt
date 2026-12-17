package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SoundSource28: ImageVector
    get() {
        if (_SoundSource28 != null) {
            return _SoundSource28!!
        }
        _SoundSource28 = ImageVector.Builder(
            name = "SoundSource28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.65f, 15.73f)
                lineToRelative(0.09f, 0.08f)
                lineToRelative(7.74f, 8.52f)
                arcToRelative(1f, 1f, 0f, false, true, -0.62f, 1.66f)
                lineToRelative(-0.12f, 0.01f)
                horizontalLineTo(6.26f)
                arcToRelative(1f, 1f, 0f, false, true, -0.82f, -1.57f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(7.74f, -8.52f)
                arcToRelative(1f, 1f, 0f, false, true, 1.39f, -0.09f)
                close()
                moveToRelative(-0.65f, 1.5f)
                lineTo(7.4f, 24.5f)
                horizontalLineToRelative(13.2f)
                lineTo(14f, 17.23f)
                close()
                moveTo(14f, 2f)
                arcToRelative(13f, 13f, 0f, false, true, 9.78f, 21.56f)
                lineToRelative(-0.09f, -0.12f)
                lineToRelative(-0.1f, -0.12f)
                lineToRelative(-0.81f, -0.9f)
                arcToRelative(11.5f, 11.5f, 0f, true, false, -17.56f, 0f)
                lineToRelative(-0.8f, 0.9f)
                curveToRelative(-0.08f, 0.07f, -0.14f, 0.16f, -0.2f, 0.25f)
                arcTo(13f, 13f, 0f, false, true, 14f, 2f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(9f, 9f, 0f, false, true, 7.08f, 14.56f)
                lineToRelative(-1.03f, -1.13f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -12.1f, 0f)
                lineToRelative(-1.03f, 1.13f)
                arcTo(9f, 9f, 0f, false, true, 14f, 6f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(5f, 5f, 0f, false, true, 4.32f, 7.52f)
                lineToRelative(-1.08f, -1.19f)
                arcTo(3.5f, 3.5f, 0f, false, false, 14f, 11.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.24f, 4.83f)
                lineToRelative(-1.08f, 1.2f)
                arcTo(5f, 5f, 0f, false, true, 14f, 10f)
                close()
            }
        }.build()
        return _SoundSource28!!
    }

@Suppress("ObjectPropertyName")
private var _SoundSource28: ImageVector? = null
