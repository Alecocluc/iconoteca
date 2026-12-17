package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SwipeRight20: ImageVector
    get() {
        if (_SwipeRight20 != null) {
            return _SwipeRight20!!
        }
        _SwipeRight20 = ImageVector.Builder(
            name = "SwipeRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, 3.6f, 2.25f)
                horizontalLineTo(8.44f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 3.5f)
                horizontalLineTo(9.6f)
                arcTo(4f, 4f, 0f, true, true, 6f, 6f)
                close()
                moveToRelative(9.28f, 7.03f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1.22f, 1.22f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(9.69f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                close()
            }
        }.build()
        return _SwipeRight20!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRight20: ImageVector? = null
