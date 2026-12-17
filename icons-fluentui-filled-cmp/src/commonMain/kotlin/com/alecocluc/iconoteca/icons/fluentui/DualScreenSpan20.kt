package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenSpan20: ImageVector
    get() {
        if (_DualScreenSpan20 != null) {
            return _DualScreenSpan20!!
        }
        _DualScreenSpan20 = ImageVector.Builder(
            name = "DualScreenSpan20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 16f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(-5.5f)
                horizontalLineToRelative(3.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                horizontalLineTo(10.5f)
                verticalLineTo(4f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
                moveTo(9.5f, 9.5f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(-5.5f)
                horizontalLineTo(5.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(5.71f, 9.5f)
                horizontalLineTo(9.5f)
                close()
            }
        }.build()
        return _DualScreenSpan20!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenSpan20: ImageVector? = null
