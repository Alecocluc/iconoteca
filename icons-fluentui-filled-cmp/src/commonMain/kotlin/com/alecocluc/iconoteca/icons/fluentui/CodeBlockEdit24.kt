package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeBlockEdit24: ImageVector
    get() {
        if (_CodeBlockEdit24 != null) {
            return _CodeBlockEdit24!!
        }
        _CodeBlockEdit24 = ImageVector.Builder(
            name = "CodeBlockEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(4.77f)
                curveToRelative(-0.95f, -0.1f, -1.93f, 0.22f, -2.66f, 0.94f)
                lineToRelative(-0.51f, 0.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.05f, -1.01f)
                lineToRelative(-3.25f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(16.19f, 12f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, 1.1f)
                lineToRelative(-2.03f, 2.04f)
                curveToRelative(-0.47f, 0.48f, -0.8f, 1.07f, -0.97f, 1.72f)
                lineTo(11.12f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveTo(7.81f, 12f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-3.25f, 3.25f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3.25f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(7.81f, 12f)
                close()
                moveToRelative(11.29f, 0.67f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _CodeBlockEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _CodeBlockEdit24: ImageVector? = null
