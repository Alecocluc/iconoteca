package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownloadOff16: ImageVector
    get() {
        if (_ArrowDownloadOff16 != null) {
            return _ArrowDownloadOff16!!
        }
        _ArrowDownloadOff16 = ImageVector.Builder(
            name = "ArrowDownloadOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.8f, 10.5f)
                lineToRelative(-1.27f, 1.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3.54f, -3.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.13f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(2.26f, 2.26f)
                verticalLineTo(7.96f)
                lineToRelative(-6.1f, -6.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.71f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.92f, -0.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, 0.56f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(8.9f)
                lineToRelative(-2.5f, -2.5f)
                close()
                moveToRelative(1.42f, -1.4f)
                lineToRelative(-1.07f, -1.07f)
                lineToRelative(0.86f, -0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.97f, -0.07f)
                lineToRelative(0.09f, 0.07f)
                curveToRelative(0.26f, 0.27f, 0.29f, 0.69f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-0.85f, 0.85f)
                close()
                moveTo(7.25f, 1.74f)
                verticalLineToRelative(3.38f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(1.65f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 1f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.75f)
                close()
            }
        }.build()
        return _ArrowDownloadOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff16: ImageVector? = null
