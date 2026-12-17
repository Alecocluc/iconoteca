package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ZoomFit20: ImageVector
    get() {
        if (_ZoomFit20 != null) {
            return _ZoomFit20!!
        }
        _ZoomFit20 = ImageVector.Builder(
            name = "ZoomFit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.86f, 7.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, -0.7f)
                lineTo(1.4f, 8.95f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.1f)
                lineToRelative(1.74f, 1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, -0.7f)
                lineToRelative(-1.74f, -1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.74f, -1.8f)
                close()
                moveToRelative(3.3f, -4.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.69f, 0.71f)
                lineToRelative(1.8f, -1.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0f)
                lineToRelative(1.8f, 1.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.72f)
                lineToRelative(-1.8f, -1.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 0f)
                lineToRelative(-1.8f, 1.74f)
                close()
                moveToRelative(9.7f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.72f, 0.7f)
                lineToRelative(1.75f, 1.8f)
                curveToRelative(0.18f, 0.2f, 0.18f, 0.51f, 0f, 0.7f)
                lineToRelative(-1.75f, 1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, 0.7f)
                lineToRelative(1.74f, -1.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.09f)
                lineToRelative(-1.74f, -1.8f)
                close()
                moveToRelative(-9.01f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.71f)
                lineToRelative(1.81f, 1.75f)
                curveToRelative(0.59f, 0.56f, 1.5f, 0.56f, 2.09f, 0f)
                lineToRelative(1.8f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.72f)
                lineToRelative(-1.8f, 1.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.8f, -1.74f)
                close()
                moveTo(8f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                close()
                moveTo(7f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _ZoomFit20!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomFit20: ImageVector? = null
