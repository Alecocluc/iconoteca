package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideTopicAdd16: ImageVector
    get() {
        if (_SlideTopicAdd16 != null) {
            return _SlideTopicAdd16!!
        }
        _SlideTopicAdd16 = ImageVector.Builder(
            name = "SlideTopicAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(0f, -3f)
                curveToRelative(-1.18f, 0f, -2.27f, 0.37f, -3.16f, 1f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 7f, 2f, 7.67f, 2f, 8.5f)
                verticalLineToRelative(3.15f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(2.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.49f, -2.24f)
                lineTo(1f, 11.5f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 6f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-5.3f, 4f)
                curveToRelative(-0.08f, 0.32f, -0.15f, 0.66f, -0.18f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.7f)
                close()
                moveToRelative(1.06f, -2f)
                curveToRelative(-0.26f, 0.3f, -0.48f, 0.64f, -0.66f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.76f)
                close()
                moveToRelative(6.24f, -6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-11f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                horizontalLineToRelative(11f)
                close()
            }
        }.build()
        return _SlideTopicAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _SlideTopicAdd16: ImageVector? = null
