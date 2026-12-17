package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ScaleFit20: ImageVector
    get() {
        if (_ScaleFit20 != null) {
            return _ScaleFit20!!
        }
        _ScaleFit20 = ImageVector.Builder(
            name = "ScaleFit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(11.12f, 6.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.05f, -0.7f)
                lineToRelative(1f, -0.88f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.67f)
                lineToRelative(-1f, -0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.76f)
                lineToRelative(2f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.76f)
                lineToRelative(-2f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.05f)
                close()
                moveTo(6.88f, 7.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.7f)
                lineToRelative(-1f, 0.88f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5.83f)
                lineToRelative(1f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.66f, 0.76f)
                lineToRelative(-2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.76f)
                lineToRelative(2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.05f)
                close()
            }
        }.build()
        return _ScaleFit20!!
    }

@Suppress("ObjectPropertyName")
private var _ScaleFit20: ImageVector? = null
