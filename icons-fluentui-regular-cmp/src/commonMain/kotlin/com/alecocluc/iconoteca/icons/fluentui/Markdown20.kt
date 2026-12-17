package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Markdown20: ImageVector
    get() {
        if (_Markdown20 != null) {
            return _Markdown20!!
        }
        _Markdown20 = ImageVector.Builder(
            name = "Markdown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(8.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(16f, 13.29f)
                verticalLineTo(4.5f)
                close()
                moveTo(2.32f, 4.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.55f, 0.14f)
                lineTo(7f, 8.75f)
                lineToRelative(4.13f, -4.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.87f, 0.33f)
                verticalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(5.8f)
                lineTo(7.37f, 9.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.74f, 0f)
                lineTo(3f, 5.8f)
                verticalLineToRelative(8.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-10f)
                curveToRelative(0f, -0.2f, 0.13f, -0.4f, 0.32f, -0.47f)
                close()
            }
        }.build()
        return _Markdown20!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown20: ImageVector? = null
