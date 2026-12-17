package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SoundWaveCircleAdd24: ImageVector
    get() {
        if (_SoundWaveCircleAdd24 != null) {
            return _SoundWaveCircleAdd24!!
        }
        _SoundWaveCircleAdd24 = ImageVector.Builder(
            name = "SoundWaveCircleAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 9.97f, 10.78f)
                arcToRelative(6.51f, 6.51f, 0f, false, false, -1.48f, -1.05f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -8.76f, 8.76f)
                curveToRelative(0.28f, 0.54f, 0.63f, 1.04f, 1.05f, 1.48f)
                lineTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(5.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(-7.25f, -6f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-3f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(6f, -0.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.77f)
                curveToRelative(-0.57f, 0.37f, -1.07f, 0.81f, -1.5f, 1.33f)
                verticalLineToRelative(-3.1f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(3f, -1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.27f)
                curveToRelative(-0.52f, 0.04f, -1.02f, 0.14f, -1.5f, 0.3f)
                verticalLineTo(8.74f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _SoundWaveCircleAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _SoundWaveCircleAdd24: ImageVector? = null
