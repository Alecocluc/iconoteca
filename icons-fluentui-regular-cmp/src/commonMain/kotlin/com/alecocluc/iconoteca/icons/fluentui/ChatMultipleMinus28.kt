package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultipleMinus28: ImageVector
    get() {
        if (_ChatMultipleMinus28 != null) {
            return _ChatMultipleMinus28!!
        }
        _ChatMultipleMinus28 = ImageVector.Builder(
            name = "ChatMultipleMinus28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(2f, 12f)
                arcToRelative(9f, 9f, 0f, true, true, 4.96f, 8.04f)
                lineToRelative(-3.39f, 0.91f)
                curveToRelative(-0.92f, 0.25f, -1.78f, -0.6f, -1.53f, -1.53f)
                lineToRelative(0.91f, -3.39f)
                arcTo(8.97f, 8.97f, 0f, false, true, 2f, 12f)
                close()
                moveToRelative(9f, -7.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -6.59f, 11.09f)
                curveToRelative(0.1f, 0.16f, 0.12f, 0.36f, 0.07f, 0.55f)
                lineToRelative(-0.88f, 3.25f)
                lineToRelative(3.26f, -0.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.55f, 0.07f)
                arcTo(7.5f, 7.5f, 0f, true, false, 11f, 4.5f)
                close()
                moveToRelative(-0.73f, 17.47f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, 10.77f, 2.07f)
                lineToRelative(3.39f, 0.91f)
                curveToRelative(0.92f, 0.25f, 1.77f, -0.6f, 1.53f, -1.53f)
                lineToRelative(-0.91f, -3.39f)
                arcToRelative(9f, 9f, 0f, false, false, -5.12f, -12.55f)
                curveToRelative(0.31f, 0.63f, 0.56f, 1.3f, 0.74f, 1.98f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2.92f, 10.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.07f, 0.55f)
                lineToRelative(0.88f, 3.25f)
                lineToRelative(-3.26f, -0.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.55f, 0.07f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, -8.21f, -0.68f)
                arcToRelative(10.09f, 10.09f, 0f, false, true, -2.11f, 0.06f)
                close()
            }
        }.build()
        return _ChatMultipleMinus28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultipleMinus28: ImageVector? = null
