package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagEdit16: ImageVector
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
                moveTo(11.1f, 5.84f)
                curveToRelative(0.26f, -0.26f, 0.56f, -0.46f, 0.87f, -0.6f)
                arcToRelative(1f, 1f, 0f, true, false, -1.02f, 0.76f)
                lineToRelative(0.15f, -0.16f)
                close()
                moveTo(13f, 4f)
                lineToRelative(-0.01f, 1f)
                curveToRelative(0.34f, -0.01f, 0.68f, 0.03f, 1f, 0.13f)
                lineTo(14f, 4.01f)
                arcTo(2f, 2f, 0f, false, false, 11.99f, 2f)
                lineToRelative(-3.25f, 0.01f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.22f, -1.41f, 0.59f)
                lineTo(2.59f, 7.3f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 0f, 2.83f)
                lineToRelative(2.68f, 2.67f)
                lineToRelative(0.16f, -0.65f)
                curveToRelative(0.04f, -0.16f, 0.1f, -0.3f, 0.15f, -0.46f)
                lineTo(3.3f, 9.43f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                lineTo(8.04f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, -0.29f)
                lineTo(11.99f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(-6.02f, 7.38f)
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
