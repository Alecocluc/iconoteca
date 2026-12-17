package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookCompass20: ImageVector
    get() {
        if (_BookCompass20 != null) {
            return _BookCompass20!!
        }
        _BookCompass20 = ImageVector.Builder(
            name = "BookCompass20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveTo(15f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(10f)
                verticalLineTo(4f)
                close()
                moveToRelative(-5f, 0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.06f)
                arcToRelative(2f, 2f, 0f, false, true, 0.74f, 3.5f)
                lineToRelative(1.22f, 2.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, 0.4f)
                lineToRelative(-1.21f, -2.73f)
                arcToRelative(2.01f, 2.01f, 0f, false, true, -0.66f, 0f)
                lineTo(8.46f, 12.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, -0.4f)
                lineToRelative(1.22f, -2.73f)
                arcToRelative(2f, 2f, 0f, false, true, 0.74f, -3.5f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-0.5f, 2.63f)
                arcToRelative(1f, 1f, 0f, true, false, 1f, 1.74f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1.74f)
                close()
            }
        }.build()
        return _BookCompass20!!
    }

@Suppress("ObjectPropertyName")
private var _BookCompass20: ImageVector? = null
