package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownloadOff20: ImageVector
    get() {
        if (_ArrowDownloadOff20 != null) {
            return _ArrowDownloadOff20!!
        }
        _ArrowDownloadOff20 = ImageVector.Builder(
            name = "ArrowDownloadOff20",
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
                lineTo(9.5f, 10.2f)
                verticalLineToRelative(4.09f)
                lineToRelative(-3.65f, -3.64f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0.76f)
                lineToRelative(4.46f, 4.46f)
                curveToRelative(0.1f, 0.11f, 0.24f, 0.19f, 0.4f, 0.19f)
                lineToRelative(0.1f, -0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.26f, -0.14f)
                lineToRelative(2.39f, -2.4f)
                lineToRelative(4.4f, 4.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(9.2f, 10.6f)
                lineToRelative(-1.55f, 1.54f)
                verticalLineTo(11.2f)
                lineToRelative(1.54f, 1.55f)
                close()
                moveToRelative(2.11f, -0.7f)
                lineToRelative(-0.7f, -0.72f)
                lineToRelative(0.68f, -0.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-0.69f, 0.7f)
                close()
                moveTo(9.5f, 7.37f)
                lineToRelative(1f, 1f)
                verticalLineTo(2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.1f)
                verticalLineToRelative(4.87f)
                close()
                moveToRelative(6f, 9.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(15.5f)
                close()
            }
        }.build()
        return _ArrowDownloadOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff20: ImageVector? = null
