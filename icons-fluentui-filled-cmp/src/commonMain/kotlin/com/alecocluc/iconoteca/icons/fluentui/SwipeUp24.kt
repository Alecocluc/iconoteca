package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SwipeUp24: ImageVector
    get() {
        if (_SwipeUp24 != null) {
            return _SwipeUp24!!
        }
        _SwipeUp24 = ImageVector.Builder(
            name = "SwipeUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 18f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(5.41f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.31f, 0.08f)
                lineToRelative(0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 0.08f, -1.32f)
                lineToRelative(-0.08f, -0.1f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.32f, -0.08f)
                lineToRelative(-0.1f, 0.08f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, 1.5f)
                lineToRelative(0.1f, -0.08f)
                lineTo(11f, 5.4f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, 2f, -9.58f)
                verticalLineToRelative(1.7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-1.7f)
                arcTo(5f, 5f, 0f, false, false, 12f, 22f)
                close()
            }
        }.build()
        return _SwipeUp24!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeUp24: ImageVector? = null
