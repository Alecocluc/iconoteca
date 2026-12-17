package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownloadOff24: ImageVector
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
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(11f, 12.06f)
                verticalLineToRelative(4.37f)
                lineToRelative(-3.72f, -3.71f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.13f)
                lineToRelative(5f, 5f)
                lineToRelative(0.09f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.7f, 0.2f, 0.97f, -0.07f)
                lineTo(15f, 16.06f)
                lineToRelative(5.72f, 5.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(13.94f, 15f)
                lineToRelative(-1.44f, 1.44f)
                verticalLineToRelative(-2.88f)
                lineTo(13.94f, 15f)
                close()
                moveToRelative(3.18f, -1.06f)
                lineToRelative(-1.06f, -1.06f)
                lineToRelative(0.16f, -0.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-0.16f, 0.16f)
                close()
                moveTo(11f, 7.82f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(2.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.65f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.74f)
                verticalLineToRelative(5.07f)
                close()
                moveToRelative(7.25f, 12.68f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(13f)
                close()
            }
        }.build()
        return _ArrowDownloadOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff24: ImageVector? = null
