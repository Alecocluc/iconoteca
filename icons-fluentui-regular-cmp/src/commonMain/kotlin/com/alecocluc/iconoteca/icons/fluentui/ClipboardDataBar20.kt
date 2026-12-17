package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardDataBar20: ImageVector
    get() {
        if (_ClipboardDataBar20 != null) {
            return _ClipboardDataBar20!!
        }
        _ClipboardDataBar20 = ImageVector.Builder(
            name = "ClipboardDataBar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.41f, 1f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 3f, 4f, 3.67f, 4f, 4.5f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1.59f)
                curveToRelative(-0.2f, -0.58f, -0.76f, -1f, -1.41f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(8f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(5.5f, 4f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.2f, 0.58f, 0.76f, 1f, 1.41f, 1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.65f, 0f, 1.2f, -0.42f, 1.41f, -1f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(7.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                close()
                moveToRelative(-3f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(8f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _ClipboardDataBar20!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardDataBar20: ImageVector? = null
