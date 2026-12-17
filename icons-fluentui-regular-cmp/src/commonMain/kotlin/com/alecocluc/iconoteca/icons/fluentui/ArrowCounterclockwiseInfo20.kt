package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwiseInfo20: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo20 != null) {
            return _ArrowCounterclockwiseInfo20!!
        }
        _ArrowCounterclockwiseInfo20 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.99f, 9.6f)
                curveToRelative(-0.33f, -0.17f, -0.68f, -0.3f, -1.04f, -0.4f)
                arcTo(6f, 6f, 0f, false, false, 5.53f, 6f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1.6f)
                arcToRelative(7f, 7f, 0f, false, true, 11.99f, 4.5f)
                close()
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, false, false, 6.6f, 6.99f)
                curveToRelative(-0.17f, -0.33f, -0.3f, -0.68f, -0.4f, -1.04f)
                arcToRelative(6f, 6f, 0f, false, true, -5.18f, -6.41f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, -0.08f)
                arcTo(7.1f, 7.1f, 0f, false, false, 3f, 10f)
                close()
                moveToRelative(7f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(4.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, -5.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo20: ImageVector? = null
