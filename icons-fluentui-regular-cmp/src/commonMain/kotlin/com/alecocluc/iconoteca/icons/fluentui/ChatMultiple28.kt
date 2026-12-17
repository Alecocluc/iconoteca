package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatMultiple28: ImageVector
    get() {
        if (_ChatMultiple28 != null) {
            return _ChatMultiple28!!
        }
        _ChatMultiple28 = ImageVector.Builder(
            name = "ChatMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 12f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 3.9f, 6.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.54f, -0.07f)
                lineToRelative(-3.26f, 0.87f)
                lineToRelative(0.88f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.07f, -0.55f)
                arcTo(7.46f, 7.46f, 0f, false, true, 3.5f, 12f)
                close()
                moveTo(11f, 3f)
                arcToRelative(9f, 9f, 0f, false, false, -8.05f, 13.03f)
                lineToRelative(-0.9f, 3.4f)
                curveToRelative(-0.26f, 0.92f, 0.6f, 1.77f, 1.52f, 1.52f)
                lineToRelative(3.4f, -0.9f)
                arcTo(9f, 9f, 0f, true, false, 11f, 3f)
                close()
                moveToRelative(6f, 22f)
                arcToRelative(8.98f, 8.98f, 0f, false, true, -6.73f, -3.03f)
                arcToRelative(10.08f, 10.08f, 0f, false, false, 2.1f, -0.06f)
                arcToRelative(7.47f, 7.47f, 0f, false, false, 8.22f, 0.68f)
                curveToRelative(0.17f, -0.1f, 0.37f, -0.12f, 0.55f, -0.07f)
                lineToRelative(3.25f, 0.87f)
                lineToRelative(-0.87f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, -0.55f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -2.91f, -10.12f)
                arcToRelative(9.93f, 9.93f, 0f, false, false, -0.75f, -1.98f)
                arcToRelative(9f, 9f, 0f, false, true, 5.12f, 12.54f)
                lineToRelative(0.9f, 3.4f)
                curveToRelative(0.25f, 0.92f, -0.6f, 1.77f, -1.52f, 1.52f)
                lineToRelative(-3.4f, -0.9f)
                arcTo(8.97f, 8.97f, 0f, false, true, 17f, 25f)
                close()
            }
        }.build()
        return _ChatMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultiple28: ImageVector? = null
