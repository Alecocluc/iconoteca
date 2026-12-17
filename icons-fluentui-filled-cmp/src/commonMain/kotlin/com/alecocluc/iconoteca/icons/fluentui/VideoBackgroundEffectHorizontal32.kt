package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoBackgroundEffectHorizontal32: ImageVector
    get() {
        if (_VideoBackgroundEffectHorizontal32 != null) {
            return _VideoBackgroundEffectHorizontal32!!
        }
        _VideoBackgroundEffectHorizontal32 = ImageVector.Builder(
            name = "VideoBackgroundEffectHorizontal32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.25f, 6f)
                curveToRelative(0.49f, -1.17f, 1.65f, -2f, 3f, -2f)
                horizontalLineToRelative(21.5f)
                curveToRelative(1.35f, 0f, 2.51f, 0.83f, 3f, 2f)
                horizontalLineTo(2.25f)
                close()
                moveTo(30f, 9.5f)
                horizontalLineToRelative(-8.52f)
                curveToRelative(0.39f, 0.6f, 0.68f, 1.28f, 0.85f, 2f)
                horizontalLineTo(30f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-28f, 0f)
                horizontalLineToRelative(8.52f)
                curveToRelative(-0.39f, 0.6f, -0.68f, 1.28f, -0.85f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                close()
                moveTo(2f, 15f)
                horizontalLineToRelative(7.81f)
                curveToRelative(0.24f, 0.73f, 0.6f, 1.4f, 1.07f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(0f, 5.5f)
                horizontalLineToRelative(5.04f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -0.54f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(22.96f, 0f)
                curveToRelative(0.35f, 0.59f, 0.54f, 1.27f, 0.54f, 2f)
                horizontalLineTo(30f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-5.04f)
                close()
                moveTo(2.25f, 26f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, -2f)
                close()
                moveToRelative(23.25f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.25f)
                curveToRelative(1.35f, 0f, 2.51f, -0.83f, 3f, -2f)
                horizontalLineTo(25.5f)
                close()
                moveToRelative(-3.31f, -11f)
                curveToRelative(-0.24f, 0.73f, -0.6f, 1.4f, -1.07f, 2f)
                horizontalLineTo(30f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-7.81f)
                close()
                moveTo(16f, 18f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
                moveTo(8f, 28f)
                verticalLineToRelative(-5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineTo(28f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _VideoBackgroundEffectHorizontal32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBackgroundEffectHorizontal32: ImageVector? = null
