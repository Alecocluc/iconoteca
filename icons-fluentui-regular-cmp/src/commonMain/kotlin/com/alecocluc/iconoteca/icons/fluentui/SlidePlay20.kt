package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlidePlay20: ImageVector
    get() {
        if (_SlidePlay20 != null) {
            return _SlidePlay20!!
        }
        _SlidePlay20 = ImageVector.Builder(
            name = "SlidePlay20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineToRelative(4.46f)
                curveToRelative(-0.1f, -0.32f, -0.16f, -0.66f, -0.19f, -1f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 15f, 3f, 14.22f, 3f, 13.25f)
                verticalLineToRelative(-6.5f)
                curveTo(3f, 5.78f, 3.78f, 5f, 4.75f, 5f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(9.6f)
                curveToRelative(0.36f, 0.18f, 0.7f, 0.4f, 1f, 0.66f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(13f, 16f)
                curveToRelative(0f, 0.38f, 0.42f, 0.62f, 0.76f, 0.42f)
                lineToRelative(2.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.85f)
                lineToRelative(-2.5f, -1.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 13f, 13f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _SlidePlay20!!
    }

@Suppress("ObjectPropertyName")
private var _SlidePlay20: ImageVector? = null
