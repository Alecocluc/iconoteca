package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SwipeRight24: ImageVector
    get() {
        if (_SwipeRight24 != null) {
            return _SwipeRight24!!
        }
        _SwipeRight24 = ImageVector.Builder(
            name = "SwipeRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.64f, 0.74f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineToRelative(12.7f)
                lineToRelative(-2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.07f, 0.98f)
                lineToRelative(0.07f, 0.08f)
                curveToRelative(0.27f, 0.27f, 0.69f, 0.3f, 0.98f, 0.07f)
                lineToRelative(0.08f, -0.07f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.07f, -0.98f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.13f, 0.98f)
                lineToRelative(0.07f, 0.08f)
                lineToRelative(2.22f, 2.22f)
                horizontalLineTo(6.74f)
                arcTo(0.75f, 0.75f, 0f, false, false, 6f, 12f)
                close()
                moveToRelative(-4f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 9.68f, 1.75f)
                horizontalLineToRelative(-1.66f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -3.5f)
                horizontalLineToRelative(1.66f)
                arcTo(5f, 5f, 0f, false, false, 2f, 12f)
                close()
            }
        }.build()
        return _SwipeRight24!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRight24: ImageVector? = null
