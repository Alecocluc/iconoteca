package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideText28: ImageVector
    get() {
        if (_SlideText28 != null) {
            return _SlideText28!!
        }
        _SlideText28 = ImageVector.Builder(
            name = "SlideText28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 7.75f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 24f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 20.25f)
                verticalLineTo(7.75f)
                close()
                moveTo(7.73f, 9f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.33f, -0.73f, 0.73f)
                verticalLineToRelative(0.04f)
                curveToRelative(0f, 0.4f, 0.33f, 0.73f, 0.73f, 0.73f)
                horizontalLineToRelative(5.54f)
                curveToRelative(0.4f, 0f, 0.73f, -0.33f, 0.73f, -0.73f)
                verticalLineToRelative(-0.04f)
                curveToRelative(0f, -0.4f, -0.33f, -0.73f, -0.73f, -0.73f)
                horizontalLineTo(7.73f)
                close()
                moveTo(7f, 13.73f)
                verticalLineToRelative(0.04f)
                curveToRelative(0f, 0.4f, 0.33f, 0.73f, 0.73f, 0.73f)
                horizontalLineToRelative(10.54f)
                curveToRelative(0.4f, 0f, 0.73f, -0.33f, 0.73f, -0.73f)
                verticalLineToRelative(-0.04f)
                curveToRelative(0f, -0.4f, -0.33f, -0.73f, -0.73f, -0.73f)
                horizontalLineTo(7.73f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.33f, -0.73f, 0.73f)
                close()
                moveTo(7.73f, 17f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.33f, -0.73f, 0.73f)
                verticalLineToRelative(0.04f)
                curveToRelative(0f, 0.4f, 0.33f, 0.73f, 0.73f, 0.73f)
                horizontalLineToRelative(7.54f)
                curveToRelative(0.4f, 0f, 0.73f, -0.33f, 0.73f, -0.73f)
                verticalLineToRelative(-0.04f)
                curveToRelative(0f, -0.4f, -0.33f, -0.73f, -0.73f, -0.73f)
                horizontalLineTo(7.73f)
                close()
            }
        }.build()
        return _SlideText28!!
    }

@Suppress("ObjectPropertyName")
private var _SlideText28: ImageVector? = null
