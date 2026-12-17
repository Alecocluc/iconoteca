package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPercent48: ImageVector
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
                moveTo(35.97f, 6.26f)
                curveToRelative(0.68f, 0.46f, 0.87f, 1.4f, 0.4f, 2.08f)
                lineToRelative(-22.26f, 33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.48f, -1.68f)
                lineToRelative(22.26f, -33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.08f, -0.4f)
                close()
                moveTo(13.5f, 9f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveTo(5f, 14.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
                moveToRelative(24f, 19f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveToRelative(5.5f, -8.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
            }
        }.build()
        return _TextPercent48!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent48: ImageVector? = null
