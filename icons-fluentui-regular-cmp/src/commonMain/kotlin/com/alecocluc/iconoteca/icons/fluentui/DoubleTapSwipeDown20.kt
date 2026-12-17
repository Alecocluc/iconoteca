package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoubleTapSwipeDown20: ImageVector
    get() {
        if (_DoubleTapSwipeDown20 != null) {
            return _DoubleTapSwipeDown20!!
        }
        _DoubleTapSwipeDown20 = ImageVector.Builder(
            name = "DoubleTapSwipeDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.35f, 17.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2.15f, 2.14f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(8.8f)
                lineToRelative(2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-3f, 3f)
                close()
                moveTo(4.5f, 7.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4f, 5.3f)
                verticalLineToRelative(-1.06f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(1.05f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -7f, -5.29f)
                close()
                moveToRelative(2f, 0f)
                curveToRelative(0f, 1.4f, 0.82f, 2.6f, 2f, 3.16f)
                verticalLineTo(9.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(1.16f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -5f, -3.16f)
                close()
            }
        }.build()
        return _DoubleTapSwipeDown20!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleTapSwipeDown20: ImageVector? = null
