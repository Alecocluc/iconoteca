package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoMultiple28: ImageVector
    get() {
        if (_VideoMultiple28 != null) {
            return _VideoMultiple28!!
        }
        _VideoMultiple28 = ImageVector.Builder(
            name = "VideoMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 8.75f, 6f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.91f, 0f, 3.48f, 1.42f, 3.72f, 3.26f)
                lineToRelative(2.94f, -1.93f)
                arcTo(2f, 2f, 0f, false, true, 26f, 9f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -3.1f, 1.67f)
                lineToRelative(-2.94f, -1.93f)
                arcTo(3.75f, 3.75f, 0f, false, true, 16.25f, 20f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5f, 16.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(15f, 5.21f)
                lineToRelative(3.73f, 2.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.77f, -0.41f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.77f, -0.41f)
                lineTo(20f, 11.04f)
                verticalLineToRelative(3.92f)
                close()
                moveTo(8.75f, 7.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.25f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(2.5f, 12.25f)
                curveToRelative(0f, -1.23f, 0.6f, -2.32f, 1.5f, -3f)
                verticalLineToRelative(7f)
                arcTo(4.75f, 4.75f, 0f, false, false, 8.75f, 21f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.18f, 0f, 0.35f, -0.01f, 0.52f, -0.03f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -3.02f, 1.53f)
                horizontalLineToRelative(-5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -6.25f, -6.25f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _VideoMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple28: ImageVector? = null
