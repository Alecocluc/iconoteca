package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownloadOff16: ImageVector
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
                moveTo(7.5f, 8.2f)
                verticalLineToRelative(2.1f)
                lineTo(4.82f, 7.6f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0.77f)
                lineToRelative(3.54f, 3.53f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.2f, 0.14f, 0.46f, 0.12f, 0.63f, -0.06f)
                lineToRelative(1.4f, -1.4f)
                lineTo(12.29f, 13f)
                horizontalLineTo(3.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(9.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, -0.32f)
                lineToRelative(1.18f, 1.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(7.5f, 8.21f)
                close()
                moveToRelative(1.54f, 1.55f)
                lineToRelative(-0.54f, 0.54f)
                verticalLineTo(9.21f)
                lineToRelative(0.54f, 0.54f)
                close()
                moveToRelative(2.12f, -0.7f)
                lineToRelative(-0.7f, -0.71f)
                lineToRelative(0.72f, -0.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.17f, 0.2f, 0.44f, 0.06f, 0.64f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-0.73f, 0.72f)
                close()
                moveTo(7.5f, 1.5f)
                verticalLineToRelative(3.88f)
                lineToRelative(1f, 1f)
                verticalLineTo(1.4f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 1f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, 0.5f)
                close()
            }
        }.build()
        return _ArrowDownloadOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff16: ImageVector? = null
