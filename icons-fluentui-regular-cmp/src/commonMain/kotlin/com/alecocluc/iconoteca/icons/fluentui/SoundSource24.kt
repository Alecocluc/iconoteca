package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SoundSource24: ImageVector
    get() {
        if (_SoundSource24 != null) {
            return _SoundSource24!!
        }
        _SoundSource24 = ImageVector.Builder(
            name = "SoundSource24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 14.76f, 5.75f)
                lineToRelative(1f, 1.13f)
                arcToRelative(10f, 10f, 0f, true, false, -14.5f, 0f)
                lineToRelative(0.98f, -1.13f)
                arcTo(8.47f, 8.47f, 0f, false, true, 3.5f, 12f)
                close()
                moveToRelative(15.75f, 0.13f)
                arcToRelative(7.1f, 7.1f, 0f, false, true, -1.78f, 4.71f)
                lineToRelative(-1f, -1.14f)
                arcToRelative(5.63f, 5.63f, 0f, true, false, -8.8f, -0.15f)
                lineTo(6.65f, 16.7f)
                arcToRelative(7.12f, 7.12f, 0f, true, true, 12.6f, -4.57f)
                close()
                moveToRelative(-3f, -0.13f)
                curveToRelative(0f, 0.94f, -0.3f, 1.8f, -0.82f, 2.51f)
                lineToRelative(-1.03f, -1.17f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -4.8f, 0f)
                lineTo(8.57f, 14.5f)
                arcTo(4.25f, 4.25f, 0f, true, true, 16.25f, 12f)
                close()
                moveToRelative(-3.69f, 0.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.12f, 0f)
                lineToRelative(-7f, 8f)
                arcTo(0.75f, 0.75f, 0f, false, false, 5f, 22f)
                horizontalLineToRelative(14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.56f, -1.24f)
                lineToRelative(-7f, -8f)
                close()
                moveToRelative(4.79f, 7.74f)
                horizontalLineTo(6.65f)
                lineTo(12f, 14.39f)
                lineToRelative(5.35f, 6.11f)
                close()
            }
        }.build()
        return _SoundSource24!!
    }

@Suppress("ObjectPropertyName")
private var _SoundSource24: ImageVector? = null
