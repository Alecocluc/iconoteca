package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagOff16: ImageVector
    get() {
        if (_TagOff16 != null) {
            return _TagOff16!!
        }
        _TagOff16 = ImageVector.Builder(
            name = "TagOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.72f, 11.43f)
                lineToRelative(3.43f, 3.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4.6f, 5.31f)
                lineToRelative(-2.01f, 2f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 0f, 2.83f)
                lineToRelative(3.3f, 3.28f)
                curveToRelative(0.78f, 0.77f, 2.05f, 0.77f, 2.83f, 0f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(2.67f, -2.66f)
                lineTo(12.14f, 10f)
                lineTo(6.02f, 3.9f)
                lineToRelative(1.3f, -1.3f)
                curveToRelative(0.38f, -0.37f, 0.89f, -0.58f, 1.42f, -0.59f)
                lineTo(11.99f, 2f)
                arcTo(2f, 2f, 0f, false, true, 14f, 4f)
                lineToRelative(-0.02f, 3.37f)
                curveToRelative(0f, 0.53f, -0.22f, 1.03f, -0.6f, 1.4f)
                close()
                moveTo(11f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _TagOff16!!
    }

@Suppress("ObjectPropertyName")
private var _TagOff16: ImageVector? = null
