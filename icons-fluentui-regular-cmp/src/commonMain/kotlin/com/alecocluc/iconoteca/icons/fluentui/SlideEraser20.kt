package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SlideEraser20: ImageVector
    get() {
        if (_SlideEraser20 != null) {
            return _SlideEraser20!!
        }
        _SlideEraser20 = ImageVector.Builder(
            name = "SlideEraser20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, -0.34f, 0.08f, -0.69f, 0.23f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.23f)
                curveToRelative(0.21f, 0.11f, 0.41f, 0.25f, 0.6f, 0.43f)
                lineToRelative(0.4f, 0.41f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(11.12f, 7.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(1.75f, 1.75f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-2.57f, 2.58f)
                lineToRelative(-3.52f, -3.52f)
                lineToRelative(2.58f, -2.57f)
                close()
                moveToRelative(-3.18f, 3.17f)
                lineToRelative(-0.57f, 0.58f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineToRelative(1.75f, 1.75f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(0.58f, -0.57f)
                lineToRelative(-3.52f, -3.52f)
                close()
            }
        }.build()
        return _SlideEraser20!!
    }

@Suppress("ObjectPropertyName")
private var _SlideEraser20: ImageVector? = null
