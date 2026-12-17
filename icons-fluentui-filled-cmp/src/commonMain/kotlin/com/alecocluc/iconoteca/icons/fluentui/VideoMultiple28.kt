package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoMultiple28: ImageVector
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
                moveTo(8.75f, 6f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5f, 9.75f)
                verticalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 8.75f, 20f)
                horizontalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19f, 16.25f)
                verticalLineToRelative(-6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 15.25f, 6f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(4f, 9.25f)
                arcToRelative(3.74f, 3.74f, 0f, false, false, -1.5f, 3f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 3.45f, 2.8f, 6.25f, 6.25f, 6.25f)
                horizontalLineToRelative(4f)
                curveToRelative(1.24f, 0f, 2.34f, -0.6f, 3.02f, -1.53f)
                arcToRelative(4.8f, 4.8f, 0f, false, true, -0.52f, 0.03f)
                horizontalLineToRelative(-6.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 4f, 16.25f)
                verticalLineToRelative(-7f)
                close()
                moveTo(26f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, -3.1f, -1.67f)
                lineTo(20f, 9.24f)
                verticalLineToRelative(7.52f)
                lineToRelative(2.9f, 1.9f)
                arcTo(2f, 2f, 0f, false, false, 26f, 17f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _VideoMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple28: ImageVector? = null
