package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DoubleTapSwipeDown16: ImageVector
    get() {
        if (_DoubleTapSwipeDown16 != null) {
            return _DoubleTapSwipeDown16!!
        }
        _DoubleTapSwipeDown16 = ImageVector.Builder(
            name = "DoubleTapSwipeDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.5f)
                arcToRelative(4f, 4f, 0f, true, true, 5.75f, 3.6f)
                verticalLineToRelative(1.62f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -3.5f, 0f)
                verticalLineTo(9.1f)
                arcTo(4f, 4f, 0f, false, true, 4f, 5.5f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -1.25f, 2.44f)
                verticalLineTo(5.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -3.5f, 0f)
                verticalLineToRelative(2.19f)
                arcTo(3f, 3f, 0f, true, true, 11f, 5.5f)
                close()
                moveToRelative(-2.25f, 0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7.19f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.22f, 1.22f)
                verticalLineTo(5.75f)
                close()
            }
        }.build()
        return _DoubleTapSwipeDown16!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleTapSwipeDown16: ImageVector? = null
