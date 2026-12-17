package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoubleSwipeUp24: ImageVector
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
                moveTo(6.75f, 18f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.74f, -0.65f)
                lineToRelative(0.01f, -0.1f)
                verticalLineTo(4.56f)
                lineToRelative(2.22f, 2.22f)
                curveToRelative(0.27f, 0.27f, 0.68f, 0.3f, 0.98f, 0.07f)
                lineToRelative(0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.07f, -0.98f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, -0.07f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.98f, 1.13f)
                lineToRelative(0.08f, -0.07f)
                lineTo(6f, 4.56f)
                verticalLineToRelative(12.69f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
                moveToRelative(10.5f, 0f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.74f, -0.65f)
                verticalLineTo(4.56f)
                lineToRelative(2.23f, 2.22f)
                curveToRelative(0.26f, 0.27f, 0.68f, 0.3f, 0.97f, 0.07f)
                lineToRelative(0.09f, -0.07f)
                curveToRelative(0.26f, -0.27f, 0.29f, -0.68f, 0.07f, -0.98f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, -0.07f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.97f, 1.13f)
                lineToRelative(0.09f, -0.07f)
                lineToRelative(2.22f, -2.22f)
                verticalLineToRelative(12.69f)
                curveToRelative(0f, 0.41f, 0.33f, 0.75f, 0.75f, 0.75f)
                close()
                moveToRelative(-10.5f, 4f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 1.75f, -9.17f)
                verticalLineToRelative(1.68f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, -3.5f, 0f)
                verticalLineToRelative(-1.68f)
                arcTo(4.75f, 4.75f, 0f, false, false, 6.75f, 22f)
                close()
                moveToRelative(10.5f, 0f)
                arcTo(4.75f, 4.75f, 0f, false, false, 19f, 12.83f)
                verticalLineToRelative(1.68f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, -3.5f, 0f)
                verticalLineToRelative(-1.68f)
                arcTo(4.75f, 4.75f, 0f, false, false, 17.25f, 22f)
                close()
            }
        }.build()
        return _DoubleSwipeUp24!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleSwipeUp24: ImageVector? = null
