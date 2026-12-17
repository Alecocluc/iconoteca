package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownloadOff28: ImageVector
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
                lineToRelative(11.03f, 11.03f)
                verticalLineToRelative(4.13f)
                lineToRelative(-4.97f, -4.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(6.25f, 6.25f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(2.6f, -2.6f)
                lineToRelative(5.34f, 5.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.22f, -0.03f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.72f, -0.97f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(12.78f, 14.9f)
                lineToRelative(-1.31f, 1.32f)
                verticalLineTo(15.8f)
                lineToRelative(1.31f, 1.32f)
                close()
                moveToRelative(-2.81f, -7.05f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6.32f)
                close()
                moveToRelative(6f, 6f)
                lineTo(18.19f, 15f)
                lineToRelative(1.53f, -1.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-1.53f, 1.53f)
                close()
            }
        }.build()
        return _ArrowDownloadOff28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff28: ImageVector? = null
