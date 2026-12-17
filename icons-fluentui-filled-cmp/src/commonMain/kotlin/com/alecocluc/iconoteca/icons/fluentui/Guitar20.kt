package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guitar20: ImageVector
    get() {
        if (_Guitar20 != null) {
            return _Guitar20!!
        }
        _Guitar20 = ImageVector.Builder(
            name = "Guitar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.5f, 3.78f)
                lineToRelative(1.11f, -1.12f)
                curveToRelative(0.23f, -0.23f, 0.6f, -0.23f, 0.83f, 0f)
                lineToRelative(0.9f, 0.9f)
                curveToRelative(0.22f, 0.23f, 0.22f, 0.6f, 0f, 0.83f)
                lineTo(16.22f, 5.5f)
                lineToRelative(-1.73f, -1.73f)
                close()
                moveToRelative(-0.72f, 0.71f)
                lineToRelative(-2.53f, 2.53f)
                lineToRelative(-0.13f, -0.13f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, -3.4f, 0.55f)
                lineToRelative(-0.34f, 0.68f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.66f, 0.32f)
                horizontalLineToRelative(-0.06f)
                arcToRelative(3.72f, 3.72f, 0f, false, false, -3.7f, 1.4f)
                arcToRelative(4.8f, 4.8f, 0f, false, false, 0.44f, 6.27f)
                lineToRelative(0.49f, 0.49f)
                arcToRelative(4.8f, 4.8f, 0f, false, false, 6.26f, 0.44f)
                arcToRelative(3.72f, 3.72f, 0f, false, false, 1.42f, -3.7f)
                lineToRelative(-0.01f, -0.06f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.32f, -0.66f)
                lineToRelative(0.68f, -0.34f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, 0.55f, -3.4f)
                lineToRelative(-0.13f, -0.13f)
                lineToRelative(2.53f, -2.53f)
                lineToRelative(-1.73f, -1.73f)
                close()
                moveToRelative(-5.41f, 7.14f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, -1.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                close()
            }
        }.build()
        return _Guitar20!!
    }

@Suppress("ObjectPropertyName")
private var _Guitar20: ImageVector? = null
