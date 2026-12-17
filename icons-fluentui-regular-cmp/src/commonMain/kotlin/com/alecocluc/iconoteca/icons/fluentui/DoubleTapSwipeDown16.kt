package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoubleTapSwipeDown16: ImageVector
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
                moveTo(4.5f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 5f, 3.16f)
                verticalLineToRelative(1.08f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -3f, 0f)
                verticalLineTo(8.66f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2f, -3.16f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(0f, 0.82f, -0.4f, 1.54f, -1f, 2f)
                verticalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 4f, -2f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(7.8f)
                lineToRelative(-1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(8.5f, 13.29f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _DoubleTapSwipeDown16!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleTapSwipeDown16: ImageVector? = null
