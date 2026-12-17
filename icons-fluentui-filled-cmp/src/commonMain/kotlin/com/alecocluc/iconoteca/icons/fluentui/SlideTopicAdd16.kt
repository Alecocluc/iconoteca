package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SlideTopicAdd16: ImageVector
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
                curveToRelative(-1.7f, 0f, -3.23f, 0.78f, -4.24f, 2f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.1f)
                curveToRelative(-0.16f, 0.32f, -0.3f, 0.65f, -0.4f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.52f)
                arcToRelative(5.56f, 5.56f, 0f, false, false, 0.58f, 3f)
                horizontalLineTo(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.49f, -2.24f)
                lineTo(1f, 11.5f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 6f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(2f, -4f)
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
