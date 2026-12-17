package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPercent16: ImageVector
    get() {
        if (_TextPercent16 != null) {
            return _TextPercent16!!
        }
        _TextPercent16 = ImageVector.Builder(
            name = "TextPercent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.96f, 2.12f)
                curveToRelative(0.35f, 0.23f, 0.44f, 0.7f, 0.2f, 1.04f)
                lineToRelative(-7.08f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.24f, -0.83f)
                lineToRelative(7.08f, -10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, -0.2f)
                close()
                moveTo(4.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveTo(1.75f, 4.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -5.5f, 0f)
                close()
                moveToRelative(8.5f, 6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
                moveTo(11.5f, 8.5f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, -5.5f)
                close()
            }
        }.build()
        return _TextPercent16!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent16: ImageVector? = null
