package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideArrowRight20: ImageVector
    get() {
        if (_SlideArrowRight20 != null) {
            return _SlideArrowRight20!!
        }
        _SlideArrowRight20 = ImageVector.Builder(
            name = "SlideArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.23f)
                curveToRelative(0.43f, -0.4f, 0.93f, -0.75f, 1.48f, -1f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(0f, 2.5f)
                horizontalLineToRelative(4.1f)
                curveToRelative(-0.16f, 0.32f, -0.3f, 0.65f, -0.4f, 1f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(-1f, 3f)
                horizontalLineToRelative(4.52f)
                curveToRelative(0.03f, 0.34f, 0.1f, 0.68f, 0.19f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(3.76f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.66f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                curveTo(3.67f, 5f, 3f, 5.67f, 3f, 6.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(14.5f, -0.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(15.29f, 14f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
            }
        }.build()
        return _SlideArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _SlideArrowRight20: ImageVector? = null
