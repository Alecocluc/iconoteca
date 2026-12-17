package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagEdit16: ImageVector
    get() {
        if (_TagEdit16 != null) {
            return _TagEdit16!!
        }
        _TagEdit16 = ImageVector.Builder(
            name = "TagEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.59f, 7.31f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 0f, 2.83f)
                lineToRelative(2.68f, 2.67f)
                lineToRelative(0.16f, -0.65f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, 0.84f, -1.49f)
                lineTo(10.95f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, 1.02f, -0.75f)
                arcToRelative(2.88f, 2.88f, 0f, false, true, 2.02f, -0.12f)
                lineTo(14f, 4.01f)
                arcTo(2f, 2f, 0f, false, false, 11.99f, 2f)
                lineToRelative(-3.25f, 0.01f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.22f, -1.41f, 0.59f)
                lineTo(2.59f, 7.3f)
                close()
                moveToRelative(4.39f, 4.07f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _TagEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _TagEdit16: ImageVector? = null
