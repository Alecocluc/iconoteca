package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageArrowCounterclockwise20: ImageVector
    get() {
        if (_ImageArrowCounterclockwise20 != null) {
            return _ImageArrowCounterclockwise20!!
        }
        _ImageArrowCounterclockwise20 = ImageVector.Builder(
            name = "ImageArrowCounterclockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-2f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.63f)
                verticalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.2f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, -0.55f, 4.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, -0.67f)
                arcTo(1.74f, 1.74f, 0f, false, false, 7.25f, 5.5f)
                arcTo(1.75f, 1.75f, 0f, false, false, 4.6f, 4f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(3.5f)
                close()
                moveToRelative(2f, 6f)
                curveToRelative(-0.9f, 0f, -1.75f, -0.22f, -2.5f, -0.6f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.65f, 0.2f, 1.25f, 0.56f, 1.74f)
                lineToRelative(5.39f, -5.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.1f, 0f)
                lineToRelative(5.4f, 5.3f)
                curveToRelative(0.34f, -0.49f, 0.55f, -1.1f, 0.55f, -1.74f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-3.6f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -4.9f, 8f)
                close()
                moveToRelative(7f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(-8.23f, 7.45f)
                curveToRelative(0.49f, 0.35f, 1.08f, 0.55f, 1.73f, 0.55f)
                horizontalLineToRelative(8f)
                curveToRelative(0.65f, 0f, 1.24f, -0.2f, 1.73f, -0.55f)
                lineToRelative(-5.38f, -5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-5.38f, 5.3f)
                close()
            }
        }.build()
        return _ImageArrowCounterclockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageArrowCounterclockwise20: ImageVector? = null
