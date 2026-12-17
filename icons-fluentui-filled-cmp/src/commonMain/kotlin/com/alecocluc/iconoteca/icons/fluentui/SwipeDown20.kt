package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SwipeDown20: ImageVector
    get() {
        if (_SwipeDown20 != null) {
            return _SwipeDown20!!
        }
        _SwipeDown20 = ImageVector.Builder(
            name = "SwipeDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, -2.25f, 3.6f)
                verticalLineTo(8.44f)
                arcToRelative(3f, 3f, 0f, true, false, -3.5f, 0f)
                verticalLineTo(9.6f)
                arcTo(4f, 4f, 0f, true, true, 14f, 6f)
                close()
                moveTo(9.47f, 17.78f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.22f, 1.22f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(9.69f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                close()
            }
        }.build()
        return _SwipeDown20!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDown20: ImageVector? = null
