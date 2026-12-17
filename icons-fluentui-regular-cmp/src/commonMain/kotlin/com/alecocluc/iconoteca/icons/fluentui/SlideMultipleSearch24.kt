package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideMultipleSearch24: ImageVector
    get() {
        if (_SlideMultipleSearch24 != null) {
            return _SlideMultipleSearch24!!
        }
        _SlideMultipleSearch24 = ImageVector.Builder(
            name = "SlideMultipleSearch24",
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
                verticalLineToRelative(4.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 1.5f, -0.88f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(10f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.25f)
                horizontalLineTo(19f)
                verticalLineToRelative(-0.25f)
                curveTo(19f, 4.01f, 18f, 3f, 16.75f, 3f)
                horizontalLineToRelative(-10f)
                close()
                moveToRelative(13f, 17.5f)
                horizontalLineToRelative(-7.78f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(9.28f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.46f)
                arcTo(5.5f, 5.5f, 0f, false, false, 5.5f, 11f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(12f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                close()
                moveTo(5.5f, 21f)
                curveToRelative(0.97f, 0f, 1.87f, -0.3f, 2.6f, -0.83f)
                lineToRelative(2.62f, 2.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.61f, -2.61f)
                arcTo(4.5f, 4.5f, 0f, true, false, 5.5f, 21f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _SlideMultipleSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _SlideMultipleSearch24: ImageVector? = null
