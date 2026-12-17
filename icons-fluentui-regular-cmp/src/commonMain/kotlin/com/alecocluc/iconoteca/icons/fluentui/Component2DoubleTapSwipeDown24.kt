package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Component2DoubleTapSwipeDown24: ImageVector
    get() {
        if (_Component2DoubleTapSwipeDown24 != null) {
            return _Component2DoubleTapSwipeDown24!!
        }
        _Component2DoubleTapSwipeDown24 = ImageVector.Builder(
            name = "Component2DoubleTapSwipeDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(10.7f)
                lineToRelative(2.22f, -2.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.08f)
                lineToRelative(0.08f, 0.08f)
                curveToRelative(0.27f, 0.26f, 0.3f, 0.68f, 0.07f, 0.97f)
                lineToRelative(-0.07f, 0.09f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.14f)
                lineToRelative(0.08f, 0.08f)
                lineToRelative(2.22f, 2.21f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(7f, 7f, 0f, false, true, 1.75f, 13.78f)
                verticalLineToRelative(-1.56f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -3.5f, 0f)
                verticalLineToRelative(1.56f)
                arcTo(7f, 7f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 1.75f, 8.65f)
                verticalLineToRelative(-1.71f)
                arcToRelative(3f, 3f, 0f, true, false, -3.5f, 0f)
                verticalLineToRelative(1.7f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12f, 4.5f)
                close()
            }
        }.build()
        return _Component2DoubleTapSwipeDown24!!
    }

@Suppress("ObjectPropertyName")
private var _Component2DoubleTapSwipeDown24: ImageVector? = null
