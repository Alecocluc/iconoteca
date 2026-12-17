package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoubleTapSwipeDown24: ImageVector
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
                moveTo(12.53f, 21.78f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2.22f, 2.22f)
                verticalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(10.69f)
                lineToRelative(2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-3.5f, 3.5f)
                close()
                moveTo(5f, 9f)
                arcToRelative(7f, 7f, 0f, false, false, 5.25f, 6.78f)
                verticalLineToRelative(-1.56f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 3.5f, 0f)
                verticalLineToRelative(1.56f)
                arcTo(7f, 7f, 0f, true, false, 5f, 9f)
                close()
                moveToRelative(2.5f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 2.75f, 4.15f)
                verticalLineToRelative(-1.71f)
                arcToRelative(3f, 3f, 0f, true, true, 3.5f, 0f)
                verticalLineToRelative(1.7f)
                arcTo(4.5f, 4.5f, 0f, true, false, 7.5f, 9f)
                close()
            }
        }.build()
        return _DoubleTapSwipeDown24!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleTapSwipeDown24: ImageVector? = null
