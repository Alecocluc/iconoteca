package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownloadOff28: ImageVector
    get() {
        if (_ArrowDownloadOff28 != null) {
            return _ArrowDownloadOff28!!
        }
        _ArrowDownloadOff28 = ImageVector.Builder(
            name = "ArrowDownloadOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(13f, 14.06f)
                verticalLineToRelative(3.53f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2.48f, -2.47f)
                lineTo(21.94f, 23f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.94f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(12.48f, 14.6f)
                lineToRelative(-0.76f, 0.77f)
                verticalLineToRelative(-1.53f)
                lineToRelative(0.76f, 0.76f)
                close()
                moveToRelative(-2.76f, -7f)
                lineToRelative(2f, 2f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(5.82f)
                close()
                moveToRelative(6.3f, 6.3f)
                lineToRelative(-1.42f, -1.42f)
                lineToRelative(1.41f, -1.4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.4f)
                lineToRelative(-1.41f, 1.42f)
                close()
            }
        }.build()
        return _ArrowDownloadOff28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff28: ImageVector? = null
