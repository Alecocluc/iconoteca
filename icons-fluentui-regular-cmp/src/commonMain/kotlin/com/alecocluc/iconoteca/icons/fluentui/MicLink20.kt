package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicLink20: ImageVector
    get() {
        if (_MicLink20 != null) {
            return _MicLink20!!
        }
        _MicLink20 = ImageVector.Builder(
            name = "MicLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 13f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
                moveTo(4f, 9.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.65f, 4.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.35f, 2.8f)
                verticalLineToRelative(0.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2.02f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -5f, -5.48f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(14.13f, 12f)
                horizontalLineToRelative(-1.1f)
                curveToRelative(0.3f, -0.6f, 0.47f, -1.28f, 0.47f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.7f, -0.13f, 1.38f, -0.37f, 2f)
                close()
                moveToRelative(-1.63f, 1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _MicLink20!!
    }

@Suppress("ObjectPropertyName")
private var _MicLink20: ImageVector? = null
