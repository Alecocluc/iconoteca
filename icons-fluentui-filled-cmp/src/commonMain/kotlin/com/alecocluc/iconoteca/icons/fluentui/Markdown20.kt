package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Markdown20: ImageVector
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
                moveTo(2.5f, 4.05f)
                curveToRelative(0.29f, -0.11f, 0.62f, -0.03f, 0.82f, 0.21f)
                lineTo(7f, 8.6f)
                lineToRelative(3.68f, -4.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.32f, 0.49f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(6.79f)
                lineToRelative(-2.93f, 3.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.14f, 0f)
                lineTo(3.5f, 6.79f)
                verticalLineToRelative(7.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.31f, 0.2f, -0.6f, 0.5f, -0.7f)
                close()
                moveToRelative(10.72f, 7.67f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(0.72f, 0.72f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(7.69f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _Markdown20!!
    }

@Suppress("ObjectPropertyName")
private var _Markdown20: ImageVector? = null
