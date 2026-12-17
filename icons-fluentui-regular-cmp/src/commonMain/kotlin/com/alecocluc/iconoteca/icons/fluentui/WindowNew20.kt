package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowNew20: ImageVector
    get() {
        if (_WindowNew20 != null) {
            return _WindowNew20!!
        }
        _WindowNew20 = ImageVector.Builder(
            name = "WindowNew20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.13f, 2.87f)
                arcTo(3f, 3f, 0f, false, true, 12f, 17f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 12.5f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 2.13f, -2.87f)
                arcTo(3f, 3f, 0f, false, true, 8f, 3f)
                horizontalLineToRelative(6f)
                close()
                moveTo(5f, 6.27f)
                arcTo(2f, 2f, 0f, false, false, 4f, 8f)
                verticalLineToRelative(4.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 16f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.73f, -1f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6.27f)
                close()
                moveTo(8f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(5.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7.7f)
                lineToRelative(-4.15f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(12.29f, 7f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _WindowNew20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNew20: ImageVector? = null
