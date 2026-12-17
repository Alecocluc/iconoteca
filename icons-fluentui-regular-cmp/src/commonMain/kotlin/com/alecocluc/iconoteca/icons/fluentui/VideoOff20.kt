package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoOff20: ImageVector
    get() {
        if (_VideoOff20 != null) {
            return _VideoOff20!!
        }
        _VideoOff20 = ImageVector.Builder(
            name = "VideoOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.48f, 1.48f)
                arcTo(3f, 3f, 0f, false, false, 2f, 7f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 2.93f, -2.36f)
                lineToRelative(4.22f, 4.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(12f, 12.7f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, 1.39f, -1.9f)
                lineTo(12f, 12.7f)
                close()
                moveTo(12f, 7f)
                verticalLineToRelative(2.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(8.54f)
                lineToRelative(3.6f, -2.5f)
                curveToRelative(0.17f, -0.1f, 0.4f, 0.01f, 0.4f, 0.21f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineToRelative(-1.71f, -1.18f)
                lineToRelative(2.19f, 2.18f)
                curveToRelative(0.5f, -0.14f, 0.92f, -0.6f, 0.92f, -1.2f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1f, -1.13f, -1.6f, -1.96f, -1.03f)
                lineTo(13f, 7.32f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6.12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _VideoOff20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff20: ImageVector? = null
