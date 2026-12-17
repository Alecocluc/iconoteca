package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkMultiple20: ImageVector
    get() {
        if (_LinkMultiple20 != null) {
            return _LinkMultiple20!!
        }
        _LinkMultiple20 = ImageVector.Builder(
            name = "LinkMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(11f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -0.87f, 5.87f)
                arcToRelative(5f, 5f, 0f, false, false, -0.13f, 1f)
                arcTo(4f, 4f, 0f, false, true, 1f, 8f)
                close()
                moveToRelative(17f, 4f)
                arcToRelative(3f, 3f, 0f, false, false, -2.13f, -2.87f)
                curveToRelative(0.08f, -0.32f, 0.12f, -0.66f, 0.13f, -1f)
                arcTo(4f, 4f, 0f, false, true, 15f, 16f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                close()
            }
        }.build()
        return _LinkMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _LinkMultiple20: ImageVector? = null
