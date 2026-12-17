package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPercent20: ImageVector
    get() {
        if (_TextPercent20 != null) {
            return _TextPercent20!!
        }
        _TextPercent20 = ImageVector.Builder(
            name = "TextPercent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.64f, 3.13f)
                curveToRelative(0.34f, 0.23f, 0.43f, 0.7f, 0.2f, 1.04f)
                lineTo(6.4f, 16.67f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.25f, -0.84f)
                lineToRelative(8.44f, -12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, -0.2f)
                close()
                moveTo(5.75f, 4.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
                moveTo(2.5f, 6.25f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                close()
                moveToRelative(10f, 7.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
                moveToRelative(1.75f, -3.25f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                close()
            }
        }.build()
        return _TextPercent20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent20: ImageVector? = null
