package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideMultipleSearch24: ImageVector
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
                moveTo(2f, 7.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(10f)
                curveTo(17.99f, 3f, 19f, 4f, 19f, 5.25f)
                verticalLineToRelative(0.25f)
                horizontalLineTo(7.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.5f, 8.75f)
                verticalLineToRelative(2.34f)
                curveToRelative(-0.94f, 0.17f, -1.8f, 0.58f, -2.5f, 1.17f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(8.43f, 11.2f)
                lineToRelative(1.54f, 1.55f)
                horizontalLineToRelative(7.78f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-12f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4.93f, 7.95f)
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
