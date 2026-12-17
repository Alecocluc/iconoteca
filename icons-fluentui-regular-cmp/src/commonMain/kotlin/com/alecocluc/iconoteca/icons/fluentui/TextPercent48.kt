package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextPercent48: ImageVector
    get() {
        if (_TextPercent48 != null) {
            return _TextPercent48!!
        }
        _TextPercent48 = ImageVector.Builder(
            name = "TextPercent48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(36f, 6.21f)
                curveToRelative(0.57f, 0.39f, 0.72f, 1.17f, 0.34f, 1.74f)
                lineToRelative(-22.6f, 33.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.07f, -1.4f)
                lineToRelative(22.6f, -33.5f)
                arcTo(1.25f, 1.25f, 0f, false, true, 36f, 6.21f)
                close()
                moveTo(13.5f, 8.5f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-8.5f, 6f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
                moveToRelative(23.5f, 19f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(6f, -8.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
            }
        }.build()
        return _TextPercent48!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent48: ImageVector? = null
