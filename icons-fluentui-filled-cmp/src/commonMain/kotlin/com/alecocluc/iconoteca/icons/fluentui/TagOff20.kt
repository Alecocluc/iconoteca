package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagOff20: ImageVector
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
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(5.79f, 6.5f)
                lineTo(3.02f, 9.25f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(4.95f, 4.95f)
                arcToRelative(2f, 2f, 0f, false, false, 2.83f, 0f)
                lineToRelative(2.76f, -2.76f)
                lineToRelative(3.59f, 3.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(14.58f, 8.25f)
                lineToRelative(-2.45f, 2.45f)
                lineTo(7.2f, 5.08f)
                lineToRelative(2.5f, -2.5f)
                arcTo(2f, 2f, 0f, false, true, 11.13f, 2f)
                lineToRelative(4.89f, 0.04f)
                arcToRelative(2f, 2f, 0f, false, true, 1.99f, 2f)
                verticalLineToRelative(4.94f)
                arcToRelative(2f, 2f, 0f, false, true, -0.58f, 1.42f)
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
