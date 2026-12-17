package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagOff20: ImageVector
    get() {
        if (_TagOff20 != null) {
            return _TagOff20!!
        }
        _TagOff20 = ImageVector.Builder(
            name = "TagOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.79f, 6.5f)
                lineTo(2.15f, 2.84f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3.6f, -3.58f)
                lineToRelative(-2.75f, 2.76f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineToRelative(-4.95f, -4.95f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineTo(5.8f, 6.49f)
                close()
                moveToRelative(7.06f, 7.06f)
                lineTo(6.5f, 7.2f)
                lineTo(3.73f, 9.96f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.95f, 4.95f)
                arcToRelative(1f, 1f, 0f, false, false, 1.41f, 0f)
                lineToRelative(2.76f, -2.76f)
                close()
                moveToRelative(3.87f, -3.87f)
                lineToRelative(-2.45f, 2.45f)
                lineToRelative(0.7f, 0.71f)
                lineToRelative(2.46f, -2.45f)
                arcTo(2f, 2f, 0f, false, false, 18f, 8.98f)
                verticalLineTo(4.03f)
                arcToRelative(2f, 2f, 0f, false, false, -1.99f, -2f)
                lineTo(11.12f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.42f, 0.58f)
                lineToRelative(-2.5f, 2.5f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(2.51f, -2.49f)
                arcToRelative(1f, 1f, 0f, false, true, 0.71f, -0.29f)
                lineToRelative(4.9f, 0.03f)
                arcToRelative(1f, 1f, 0f, false, true, 0.99f, 1f)
                verticalLineToRelative(4.95f)
                arcToRelative(1f, 1f, 0f, false, true, -0.29f, 0.7f)
                close()
                moveTo(14f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _TagOff20!!
    }

@Suppress("ObjectPropertyName")
private var _TagOff20: ImageVector? = null
