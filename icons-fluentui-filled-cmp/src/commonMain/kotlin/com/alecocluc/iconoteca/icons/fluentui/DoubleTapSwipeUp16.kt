package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DoubleTapSwipeUp16: ImageVector
    get() {
        if (_DoubleTapSwipeUp16 != null) {
            return _DoubleTapSwipeUp16!!
        }
        _DoubleTapSwipeUp16 = ImageVector.Builder(
            name = "DoubleTapSwipeUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 10.5f)
                arcToRelative(4f, 4f, 0f, true, false, 5.75f, -3.6f)
                verticalLineTo(5.28f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -3.5f, 0f)
                verticalLineTo(6.9f)
                arcTo(4f, 4f, 0f, false, false, 4f, 10.5f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, -1.25f, -2.44f)
                verticalLineToRelative(2.19f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                verticalLineTo(8.06f)
                arcTo(3f, 3f, 0f, true, false, 11f, 10.5f)
                close()
                moveToRelative(-2.25f, -0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3.06f)
                lineTo(6.03f, 4.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(8.75f, 3.06f)
                verticalLineToRelative(7.19f)
                close()
            }
        }.build()
        return _DoubleTapSwipeUp16!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleTapSwipeUp16: ImageVector? = null
