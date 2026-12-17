package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SoundWaveCircleAdd28: ImageVector
    get() {
        if (_SoundWaveCircleAdd28 != null) {
            return _SoundWaveCircleAdd28!!
        }
        _SoundWaveCircleAdd28 = ImageVector.Builder(
            name = "SoundWaveCircleAdd28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 14f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, -13f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, false, true, 11.93f, 13.33f)
                arcTo(7.48f, 7.48f, 0f, false, false, 20f, 13.02f)
                verticalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3.52f)
                curveToRelative(-0.72f, 0.2f, -1.39f, 0.5f, -2f, 0.89f)
                verticalLineToRelative(-2.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3.65f)
                arcToRelative(7.47f, 7.47f, 0f, false, false, 0.33f, 10.53f)
                arcTo(12f, 12f, 0f, true, true, 14f, 2f)
                close()
                moveToRelative(6.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(-8.25f, -7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(-3.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _SoundWaveCircleAdd28!!
    }

@Suppress("ObjectPropertyName")
private var _SoundWaveCircleAdd28: ImageVector? = null
