package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DoubleTapSwipeDown24: ImageVector
    get() {
        if (_DoubleTapSwipeDown24 != null) {
            return _DoubleTapSwipeDown24!!
        }
        _DoubleTapSwipeDown24 = ImageVector.Builder(
            name = "DoubleTapSwipeDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.7f, 21.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.4f)
                lineToRelative(1.3f, 1.29f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(9.59f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-3f, 3f)
                close()
                moveTo(4.5f, 9f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 5.5f, 7.23f)
                verticalLineToRelative(-2.1f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(2.1f)
                arcTo(7.5f, 7.5f, 0f, true, false, 4.5f, 9f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 2.5f, 4.03f)
                verticalLineTo(10.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(2.53f)
                arcTo(4.5f, 4.5f, 0f, true, false, 7.5f, 9f)
                close()
            }
        }.build()
        return _DoubleTapSwipeDown24!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleTapSwipeDown24: ImageVector? = null
