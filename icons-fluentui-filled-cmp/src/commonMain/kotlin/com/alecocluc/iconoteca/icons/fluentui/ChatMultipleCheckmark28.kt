package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatMultipleCheckmark28: ImageVector
    get() {
        if (_ChatMultipleCheckmark28 != null) {
            return _ChatMultipleCheckmark28!!
        }
        _ChatMultipleCheckmark28 = ImageVector.Builder(
            name = "ChatMultipleCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 12f)
                arcToRelative(9f, 9f, 0f, true, true, 4.96f, 8.04f)
                lineToRelative(-3.39f, 0.91f)
                curveToRelative(-0.92f, 0.25f, -1.78f, -0.6f, -1.53f, -1.53f)
                lineToRelative(0.91f, -3.39f)
                arcTo(8.97f, 8.97f, 0f, false, true, 2f, 12f)
                close()
                moveToRelative(12.22f, -3.03f)
                lineToRelative(-4.47f, 4.47f)
                lineToRelative(-1.97f, -1.97f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.13f)
                lineToRelative(2.5f, 2.5f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.71f, 0.2f, 0.98f, -0.07f)
                lineToRelative(5f, -5f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.13f, -0.98f)
                close()
                moveToRelative(-3.95f, 13f)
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
        return _ChatMultipleCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultipleCheckmark28: ImageVector? = null
