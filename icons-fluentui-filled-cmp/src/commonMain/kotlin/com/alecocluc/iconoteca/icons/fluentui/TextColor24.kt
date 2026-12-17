package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextColor24: ImageVector
    get() {
        if (_TextColor24 != null) {
            return _TextColor24!!
        }
        _TextColor24 = ImageVector.Builder(
            name = "TextColor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 15f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 22f, 3f, 21f, 3f, 19.75f)
                verticalLineToRelative(-2.5f)
                curveTo(3f, 16.01f, 4f, 15f, 5.25f, 15f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(12f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.93f, 0.63f)
                lineToRelative(3.75f, 9.5f)
                arcToRelative(1f, 1f, 0f, true, true, -1.86f, 0.74f)
                lineTo(13.89f, 10f)
                horizontalLineTo(10.1f)
                lineToRelative(-0.93f, 2.37f)
                arcToRelative(1f, 1f, 0f, true, true, -1.86f, -0.74f)
                lineToRelative(3.75f, -9.5f)
                lineToRelative(0.07f, -0.13f)
                arcToRelative(1f, 1f, 0f, false, true, 0.86f, -0.5f)
                close()
                moveTo(10.9f, 8f)
                horizontalLineToRelative(2.2f)
                lineTo(12f, 5.22f)
                lineTo(10.9f, 8f)
                close()
            }
        }.build()
        return _TextColor24!!
    }

@Suppress("ObjectPropertyName")
private var _TextColor24: ImageVector? = null
