package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownloadOff24: ImageVector
    get() {
        if (_ArrowDownloadOff24 != null) {
            return _ArrowDownloadOff24!!
        }
        _ArrowDownloadOff24 = ImageVector.Builder(
            name = "ArrowDownloadOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 12.06f)
                verticalLineToRelative(3.03f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2.23f, -2.22f)
                lineToRelative(4f, 4.01f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.94f)
                lineToRelative(0.72f, 0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(11f, 12.06f)
                close()
                moveToRelative(2.51f, 2.51f)
                lineToRelative(-0.51f, 0.52f)
                verticalLineToRelative(-1.03f)
                lineToRelative(0.51f, 0.51f)
                close()
                moveToRelative(3.54f, -0.7f)
                lineToRelative(-1.42f, -1.42f)
                lineToRelative(0.66f, -0.66f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineToRelative(-0.66f, 0.66f)
                close()
                moveTo(11f, 7.82f)
                lineToRelative(2f, 2f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4.82f)
                close()
            }
        }.build()
        return _ArrowDownloadOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff24: ImageVector? = null
