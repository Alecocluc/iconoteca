package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoProhibited20: ImageVector
    get() {
        if (_VideoProhibited20 != null) {
            return _VideoProhibited20!!
        }
        _VideoProhibited20 = ImageVector.Builder(
            name = "VideoProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-2.1f, 7.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
                moveTo(10f, 4f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.32f)
                lineToRelative(3.04f, -2.1f)
                curveToRelative(0.83f, -0.57f, 1.96f, 0.02f, 1.96f, 1.03f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1f, -1.13f, 1.6f, -1.96f, 1.03f)
                lineTo(13f, 12.68f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, -2.59f, 2.97f)
                curveToRelative(0.19f, -0.36f, 0.33f, -0.75f, 0.43f, -1.16f)
                arcTo(2f, 2f, 0f, false, false, 12f, 13f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1.6f)
                curveToRelative(-0.36f, 0.18f, -0.7f, 0.4f, -1f, 0.66f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-4.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.8f, 5.6f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -2.1f, -0.7f)
                close()
                moveTo(17f, 6.25f)
                curveToRelative(0f, -0.2f, -0.23f, -0.32f, -0.4f, -0.2f)
                lineTo(13f, 8.54f)
                verticalLineToRelative(2.92f)
                lineToRelative(3.6f, 2.5f)
                curveToRelative(0.17f, 0.1f, 0.4f, -0.01f, 0.4f, -0.21f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _VideoProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoProhibited20: ImageVector? = null
