package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Markdown16: ImageVector
    get() {
        if (_Markdown16 != null) {
            return _Markdown16!!
        }
        _Markdown16 = ImageVector.Builder(
            name = "Markdown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.12f, 3.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.88f, 0.33f)
                verticalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.83f)
                lineToRelative(-2.62f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0f)
                lineTo(3f, 4.83f)
                verticalLineToRelative(6.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.88f, -0.33f)
                lineTo(6f, 6.74f)
                lineToRelative(3.12f, -3.57f)
                close()
                moveTo(13.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(13f, 10.29f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Markdown16!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown16: ImageVector? = null
