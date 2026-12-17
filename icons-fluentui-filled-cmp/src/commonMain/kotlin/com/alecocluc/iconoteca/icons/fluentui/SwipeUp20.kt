package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SwipeUp20: ImageVector
    get() {
        if (_SwipeUp20 != null) {
            return _SwipeUp20!!
        }
        _SwipeUp20 = ImageVector.Builder(
            name = "SwipeUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.53f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(1.22f, -1.22f)
                verticalLineToRelative(9.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(4.56f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveTo(6f, 14f)
                arcToRelative(4f, 4f, 0f, false, true, 2.25f, -3.6f)
                verticalLineToRelative(1.16f)
                arcToRelative(3f, 3f, 0f, true, false, 3.5f, 0f)
                verticalLineTo(10.4f)
                arcTo(4f, 4f, 0f, true, true, 6f, 14f)
                close()
            }
        }.build()
        return _SwipeUp20!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeUp20: ImageVector? = null
