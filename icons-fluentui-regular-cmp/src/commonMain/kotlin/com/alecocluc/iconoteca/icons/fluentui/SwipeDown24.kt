package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SwipeDown24: ImageVector
    get() {
        if (_SwipeDown24 != null) {
            return _SwipeDown24!!
        }
        _SwipeDown24 = ImageVector.Builder(
            name = "SwipeDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.64f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(12.7f)
                lineToRelative(2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.69f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.13f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(2.22f, 2.22f)
                verticalLineTo(6.74f)
                curveToRelative(0f, -0.4f, 0.34f, -0.74f, 0.75f, -0.74f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(5f, 5f, 0f, false, true, 1.75f, 9.68f)
                verticalLineToRelative(-1.66f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -3.5f, 0f)
                verticalLineToRelative(1.66f)
                arcTo(5f, 5f, 0f, false, true, 12f, 2f)
                close()
            }
        }.build()
        return _SwipeDown24!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDown24: ImageVector? = null
