package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenMirror20: ImageVector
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
                moveTo(4f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveTo(3f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(10f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                close()
                moveToRelative(7.5f, 9f)
                verticalLineTo(5f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(6.25f, 8f)
                curveToRelative(0.18f, 0f, 0.34f, 0.1f, 0.43f, 0.25f)
                lineToRelative(1.75f, 3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8f, 12f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.75f)
                lineToRelative(1.75f, -3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.25f, 8f)
                close()
                moveToRelative(0.88f, 3f)
                lineToRelative(-0.88f, -1.5f)
                lineToRelative(-0.88f, 1.5f)
                horizontalLineToRelative(1.76f)
                close()
                moveToRelative(7.05f, -2.75f)
                lineToRelative(1.75f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, 0.75f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.75f)
                lineToRelative(1.75f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.86f, 0f)
                close()
                moveToRelative(0.45f, 2.75f)
                lineToRelative(-0.88f, -1.5f)
                lineToRelative(-0.88f, 1.5f)
                horizontalLineToRelative(1.76f)
                close()
            }
        }.build()
        return _DualScreenMirror20!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenMirror20: ImageVector? = null
