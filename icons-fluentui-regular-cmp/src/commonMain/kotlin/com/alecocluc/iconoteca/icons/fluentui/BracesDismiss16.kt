package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BracesDismiss16: ImageVector
    get() {
        if (_BracesDismiss16 != null) {
            return _BracesDismiss16!!
        }
        _BracesDismiss16 = ImageVector.Builder(
            name = "BracesDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 2f, 7f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.38f, -0.14f, 0.74f, -0.38f, 1f)
                curveToRelative(0.24f, 0.27f, 0.38f, 0.62f, 0.38f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(10f, -6f)
                arcTo(0.5f, 0.5f, 0f, false, true, 14f, 7f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.38f, 0.14f, 0.74f, 0.38f, 1f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13f, 9f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(12f, 8f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                close()
                moveTo(9.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-0.8f, 0.8f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.8f, 0.8f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(0.8f, -0.8f)
                lineToRelative(0.8f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.7f, 8f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _BracesDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _BracesDismiss16: ImageVector? = null
