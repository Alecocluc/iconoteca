package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMinimize16: ImageVector
    get() {
        if (_ArrowMinimize16 != null) {
            return _ArrowMinimize16!!
        }
        _ArrowMinimize16 = ImageVector.Builder(
            name = "ArrowMinimize16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10f, 5.29f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.9f)
                curveToRelative(0f, 0.33f, 0.27f, 0.6f, 0.6f, 0.6f)
                horizontalLineToRelative(2.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(3.15f, -3.15f)
                close()
                moveTo(6.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1.8f)
                lineToRelative(-3.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(5.29f, 10f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.9f)
                curveToRelative(0.33f, 0f, 0.6f, 0.27f, 0.6f, 0.6f)
                verticalLineToRelative(2.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _ArrowMinimize16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimize16: ImageVector? = null
