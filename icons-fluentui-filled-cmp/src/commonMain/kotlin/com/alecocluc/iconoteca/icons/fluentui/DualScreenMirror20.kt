package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenMirror20: ImageVector
    get() {
        if (_DualScreenMirror20 != null) {
            return _DualScreenMirror20!!
        }
        _DualScreenMirror20 = ImageVector.Builder(
            name = "DualScreenMirror20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 16f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-1f, -12f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(4f)
                close()
                moveTo(5.75f, 8f)
                curveToRelative(0.18f, 0f, 0.34f, 0.1f, 0.43f, 0.25f)
                lineToRelative(1.75f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, 0.75f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.75f)
                lineToRelative(1.75f, -3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5.75f, 8f)
                close()
                moveToRelative(8.93f, 0.25f)
                lineToRelative(1.75f, 3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 16f, 12f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.75f)
                lineToRelative(1.75f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.86f, 0f)
                close()
            }
        }.build()
        return _DualScreenMirror20!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenMirror20: ImageVector? = null
