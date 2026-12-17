package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DoubleTapSwipeUp20: ImageVector
    get() {
        if (_DoubleTapSwipeUp20 != null) {
            return _DoubleTapSwipeUp20!!
        }
        _DoubleTapSwipeUp20 = ImageVector.Builder(
            name = "DoubleTapSwipeUp20",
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
                verticalLineToRelative(7.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(4.56f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveTo(4.25f, 12.5f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 4f, -5.48f)
                verticalLineToRelative(1.6f)
                arcToRelative(4.25f, 4.25f, 0f, true, false, 3.5f, 0f)
                verticalLineToRelative(-1.6f)
                arcToRelative(5.75f, 5.75f, 0f, true, true, -7.5f, 5.48f)
                close()
                moveToRelative(2.5f, 0f)
                curveToRelative(0f, -1.15f, 0.6f, -2.16f, 1.5f, -2.74f)
                verticalLineToRelative(2.74f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 3.5f, 0f)
                verticalLineTo(9.76f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, -5f, 2.74f)
                close()
            }
        }.build()
        return _DoubleTapSwipeUp20!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleTapSwipeUp20: ImageVector? = null
