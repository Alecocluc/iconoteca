package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentTarget20: ImageVector
    get() {
        if (_DocumentTarget20 != null) {
            return _DocumentTarget20!!
        }
        _DocumentTarget20 = ImageVector.Builder(
            name = "DocumentTarget20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(8.33f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 1.42f, -2.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.96f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, -2.77f, -2.77f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.96f, 0f)
                horizontalLineTo(4f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.54f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2.04f, 14f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.54f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 17.96f)
                verticalLineToRelative(0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.54f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.96f, 15f)
                horizontalLineToRelative(0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.54f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6f, 11.04f)
                verticalLineToRelative(-0.54f)
                close()
                moveToRelative(2f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _DocumentTarget20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTarget20: ImageVector? = null
