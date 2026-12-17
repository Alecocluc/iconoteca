package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideMultipleArrowRight24: ImageVector
    get() {
        if (_SlideMultipleArrowRight24 != null) {
            return _SlideMultipleArrowRight24!!
        }
        _SlideMultipleArrowRight24 = ImageVector.Builder(
            name = "SlideMultipleArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(10f)
                curveTo(17.99f, 3f, 19f, 4f, 19f, 5.25f)
                verticalLineToRelative(0.25f)
                horizontalLineTo(7.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.5f, 8.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(-0.25f)
                curveTo(3.01f, 17f, 2f, 16f, 2f, 14.75f)
                verticalLineToRelative(-7f)
                close()
                moveTo(7.75f, 6.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(3.98f)
                arcTo(6.5f, 6.5f, 0f, false, true, 22f, 12.81f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-12f)
                close()
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-3f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _SlideMultipleArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _SlideMultipleArrowRight24: ImageVector? = null
