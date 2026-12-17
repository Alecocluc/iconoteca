package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Accessibility28: ImageVector
    get() {
        if (_Accessibility28 != null) {
            return _Accessibility28!!
        }
        _Accessibility28 = ImageVector.Builder(
            name = "Accessibility28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7.5f)
                arcTo(2.75f, 2.75f, 0f, true, false, 14f, 2f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, 5.5f)
                close()
                moveTo(6.24f, 5.12f)
                arcToRelative(2.48f, 2.48f, 0f, true, false, -1.53f, 4.71f)
                lineToRelative(4.6f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.69f, 0.95f)
                verticalLineToRelative(3.1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.07f, 0.37f)
                lineTo(7.18f, 22.6f)
                curveToRelative(-0.51f, 1.27f, 0.1f, 2.7f, 1.36f, 3.22f)
                curveToRelative(1.26f, 0.51f, 2.7f, -0.1f, 3.21f, -1.36f)
                lineToRelative(1.77f, -4.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.93f, 0f)
                lineToRelative(1.78f, 4.4f)
                arcToRelative(2.48f, 2.48f, 0f, true, false, 4.59f, -1.86f)
                lineToRelative(-2.75f, -6.8f)
                arcToRelative(1f, 1f, 0f, false, true, -0.07f, -0.37f)
                verticalLineToRelative(-3.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, -0.95f)
                lineToRelative(4.59f, -1.5f)
                arcToRelative(2.48f, 2.48f, 0f, false, false, -1.53f, -4.7f)
                lineToRelative(-3.11f, 1f)
                curveToRelative(-0.46f, 0.15f, -0.8f, 0.47f, -1.01f, 0.82f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -7.28f, 0f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -1f, -0.82f)
                lineToRelative(-3.12f, -1f)
                close()
            }
        }.build()
        return _Accessibility28!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility28: ImageVector? = null
