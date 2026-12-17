package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DoubleSwipeDown20: ImageVector
    get() {
        if (_DoubleSwipeDown20 != null) {
            return _DoubleSwipeDown20!!
        }
        _DoubleSwipeDown20 = ImageVector.Builder(
            name = "DoubleSwipeDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.28f, 17.78f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineTo(5f, 15.44f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(9.69f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                close()
                moveTo(2f, 5.75f)
                curveToRelative(0f, 1.44f, 0.81f, 2.69f, 2f, 3.32f)
                verticalLineToRelative(-1.9f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 3.5f, 0f)
                verticalLineToRelative(1.9f)
                arcTo(3.75f, 3.75f, 0f, true, false, 2f, 5.75f)
                close()
                moveToRelative(10.5f, 3.32f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 3.5f, 0f)
                verticalLineToRelative(-1.9f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -3.5f, 0f)
                verticalLineToRelative(1.9f)
                close()
                moveToRelative(2.28f, 8.71f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.22f, 1.22f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(9.69f)
                lineToRelative(1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                close()
            }
        }.build()
        return _DoubleSwipeDown20!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleSwipeDown20: ImageVector? = null
