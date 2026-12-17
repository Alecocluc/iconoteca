package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentPill20: ImageVector
    get() {
        if (_DocumentPill20 != null) {
            return _DocumentPill20!!
        }
        _DocumentPill20 = ImageVector.Builder(
            name = "DocumentPill20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3.2f)
                arcToRelative(3.61f, 3.61f, 0f, false, true, -0.29f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(1.2f)
                curveToRelative(0.32f, -0.14f, 0.66f, -0.24f, 1f, -0.29f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineToRelative(-3.91f, -3.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.59f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.8f, 5f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.2f)
                lineTo(14.8f, 7f)
                close()
                moveToRelative(3.55f, 3.65f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.7f, 0f)
                lineToRelative(-4f, 4f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 3.7f, 3.7f)
                lineToRelative(4f, -4f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 0f, -3.7f)
                close()
                moveToRelative(-3f, 0.7f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 2.3f, 2.3f)
                lineTo(16f, 15.29f)
                lineTo(13.7f, 13f)
                lineToRelative(1.65f, -1.65f)
                close()
                moveToRelative(-2.2f, 4.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                close()
            }
        }.build()
        return _DocumentPill20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPill20: ImageVector? = null
