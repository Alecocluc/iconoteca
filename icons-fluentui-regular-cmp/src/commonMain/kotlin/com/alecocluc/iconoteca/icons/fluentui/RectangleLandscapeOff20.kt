package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RectangleLandscapeOff20: ImageVector
    get() {
        if (_RectangleLandscapeOff20 != null) {
            return _RectangleLandscapeOff20!!
        }
        _RectangleLandscapeOff20 = ImageVector.Builder(
            name = "RectangleLandscapeOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.87f, -1.87f)
                lineTo(15f, 16f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 1.63f, -2.67f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(15f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.8f, -0.31f, 1.52f, -0.82f, 2.06f)
                lineToRelative(-0.7f, -0.7f)
                curveToRelative(0.32f, -0.37f, 0.52f, -0.84f, 0.52f, -1.36f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7.12f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(15f)
                close()
                moveTo(4.39f, 5.1f)
                arcTo(2f, 2f, 0f, false, false, 3f, 7f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.3f)
                lineTo(4.38f, 5.1f)
                close()
            }
        }.build()
        return _RectangleLandscapeOff20!!
    }

@Suppress("ObjectPropertyName")
private var _RectangleLandscapeOff20: ImageVector? = null
