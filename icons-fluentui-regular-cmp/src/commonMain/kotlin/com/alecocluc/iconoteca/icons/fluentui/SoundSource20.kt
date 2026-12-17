package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SoundSource20: ImageVector
    get() {
        if (_SoundSource20 != null) {
            return _SoundSource20!!
        }
        _SoundSource20 = ImageVector.Builder(
            name = "SoundSource20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, 12.14f, 4.75f)
                lineToRelative(0.65f, 0.77f)
                arcToRelative(8f, 8f, 0f, true, false, -11.58f, 0f)
                lineToRelative(0.65f, -0.77f)
                arcTo(6.97f, 6.97f, 0f, false, true, 3f, 10f)
                close()
                moveToRelative(11.16f, 3.6f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -8.32f, 0f)
                lineToRelative(0.65f, -0.78f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 7.01f, 0f)
                lineToRelative(0.66f, 0.78f)
                close()
                moveToRelative(-1.65f, -1.96f)
                arcToRelative(3f, 3f, 0f, true, false, -5.02f, 0f)
                lineToRelative(0.69f, -0.81f)
                arcToRelative(2f, 2f, 0f, true, true, 3.64f, 0f)
                lineToRelative(0.69f, 0.81f)
                close()
                moveToRelative(-2.13f, -0.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, 0f)
                lineToRelative(-5.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, 0.82f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, -0.82f)
                lineToRelative(-5.5f, -6.5f)
                close()
                moveTo(14.42f, 17f)
                horizontalLineTo(5.58f)
                lineTo(10f, 11.77f)
                lineTo(14.42f, 17f)
                close()
            }
        }.build()
        return _SoundSource20!!
    }

@Suppress("ObjectPropertyName")
private var _SoundSource20: ImageVector? = null
