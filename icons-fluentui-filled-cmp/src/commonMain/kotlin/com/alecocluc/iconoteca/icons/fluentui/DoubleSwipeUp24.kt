package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DoubleSwipeUp24: ImageVector
    get() {
        if (_DoubleSwipeUp24 != null) {
            return _DoubleSwipeUp24!!
        }
        _DoubleSwipeUp24 = ImageVector.Builder(
            name = "DoubleSwipeUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.2f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 1.4f)
                lineToRelative(1.3f, -1.29f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.42f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(12.5f, 17f)
                arcToRelative(5f, 5f, 0f, false, true, 3f, -4.58f)
                verticalLineToRelative(2.34f)
                arcToRelative(3f, 3f, 0f, false, false, 2f, 5.24f)
                arcToRelative(3f, 3f, 0f, false, false, 2f, -5.24f)
                verticalLineToRelative(-2.34f)
                arcToRelative(5f, 5f, 0f, true, true, -7f, 4.58f)
                close()
                moveToRelative(-8f, -4.58f)
                arcToRelative(5f, 5f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(2.34f)
                arcToRelative(3f, 3f, 0f, false, true, -2f, 5.24f)
                arcToRelative(3f, 3f, 0f, false, true, -2f, -5.24f)
                verticalLineToRelative(-2.34f)
                close()
                moveTo(7.2f, 2.29f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 1.42f)
                lineToRelative(1.3f, -1.3f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-3f, -3f)
                close()
            }
        }.build()
        return _DoubleSwipeUp24!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleSwipeUp24: ImageVector? = null
