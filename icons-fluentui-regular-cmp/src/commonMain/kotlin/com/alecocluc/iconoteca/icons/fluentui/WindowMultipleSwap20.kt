package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowMultipleSwap20: ImageVector
    get() {
        if (_WindowMultipleSwap20 != null) {
            return _WindowMultipleSwap20!!
        }
        _WindowMultipleSwap20 = ImageVector.Builder(
            name = "WindowMultipleSwap20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 4.5f)
                verticalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-1.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.09f)
                curveToRelative(-0.2f, 0.07f, -0.4f, 0.19f, -0.56f, 0.35f)
                lineToRelative(-0.44f, 0.44f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-8f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                close()
                moveTo(14f, 18f)
                horizontalLineTo(7.5f)
                curveToRelative(0.38f, 0f, 0.77f, -0.15f, 1.06f, -0.44f)
                lineToRelative(0.56f, -0.56f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineTo(5.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                close()
                moveToRelative(-4.15f, -3.15f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(8.29f, 15f)
                horizontalLineTo(2.71f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(2.71f, 14f)
                horizontalLineTo(8.3f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                close()
                moveTo(3.25f, 14f)
                horizontalLineToRelative(1.32f)
            }
        }.build()
        return _WindowMultipleSwap20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowMultipleSwap20: ImageVector? = null
