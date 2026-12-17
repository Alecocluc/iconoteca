package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSwap24: ImageVector
    get() {
        if (_ArrowSwap24 != null) {
            return _ArrowSwap24!!
        }
        _ArrowSwap24 = ImageVector.Builder(
            name = "ArrowSwap24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.78f, 2.22f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.26f, 0.26f, 0.29f, 0.68f, 0.07f, 0.97f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.97f)
                lineToRelative(0.07f, -0.08f)
                lineTo(16.94f, 8f)
                horizontalLineTo(5.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.38f, 0.27f, -0.7f, 0.64f, -0.75f)
                horizontalLineTo(16.94f)
                lineToRelative(-3.22f, -3.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(4.5f, 4.5f)
                lineToRelative(-4.5f, -4.5f)
                close()
                moveToRelative(4.72f, 14.43f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.64f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineTo(7.06f)
                lineToRelative(3.22f, 3.22f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.08f, 0.98f)
                lineToRelative(-0.08f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.97f, 0.07f)
                lineToRelative(-0.09f, -0.07f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.97f)
                lineToRelative(0.07f, -0.09f)
                lineToRelative(4.5f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.14f, 0.98f)
                lineToRelative(-0.08f, 0.08f)
                lineTo(7.07f, 16f)
                horizontalLineToRelative(11.69f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(0.1f)
                verticalLineToRelative(-0.1f)
                close()
            }
        }.build()
        return _ArrowSwap24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSwap24: ImageVector? = null
