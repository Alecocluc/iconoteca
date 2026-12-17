package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyReset20: ImageVector
    get() {
        if (_KeyReset20 != null) {
            return _KeyReset20!!
        }
        _KeyReset20 = ImageVector.Builder(
            name = "KeyReset20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 2f)
                arcToRelative(5.45f, 5.45f, 0f, false, false, -5.38f, 6.67f)
                curveToRelative(0.06f, 0.27f, 0f, 0.5f, -0.14f, 0.64f)
                lineToRelative(-4.54f, 4.54f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 14.91f)
                verticalLineToRelative(1.59f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.51f, 0.26f, -0.96f, 0.65f, -1.23f)
                lineToRelative(-1.21f, -1.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.13f)
                lineToRelative(2f, -2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12.9f, 9f)
                horizontalLineTo(14f)
                arcToRelative(5f, 5f, 0f, false, true, 3.3f, 1.24f)
                arcTo(5.54f, 5.54f, 0f, false, false, 12.5f, 2f)
                close()
                moveTo(14f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(-2.15f, 3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(10.71f, 11f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, true, true, -3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 4f, -4f)
                horizontalLineToRelative(-3.3f)
                lineToRelative(1.15f, -1.15f)
                close()
            }
        }.build()
        return _KeyReset20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyReset20: ImageVector? = null
