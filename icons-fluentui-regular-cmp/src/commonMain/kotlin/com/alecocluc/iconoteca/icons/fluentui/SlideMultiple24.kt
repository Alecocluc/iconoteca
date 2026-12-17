package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideMultiple24: ImageVector
    get() {
        if (_SlideMultiple24 != null) {
            return _SlideMultiple24!!
        }
        _SlideMultiple24 = ImageVector.Builder(
            name = "SlideMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3f)
                arcTo(4.75f, 4.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(7f)
                curveTo(2f, 15.99f, 3f, 17f, 4.25f, 17f)
                horizontalLineToRelative(0.25f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(10f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.25f)
                horizontalLineTo(19f)
                verticalLineToRelative(-0.25f)
                curveTo(19f, 4.01f, 18f, 3f, 16.75f, 3f)
                horizontalLineToRelative(-10f)
                close()
                moveToRelative(1f, 3.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(12f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-12f)
                close()
                moveTo(7f, 8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _SlideMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _SlideMultiple24: ImageVector? = null
