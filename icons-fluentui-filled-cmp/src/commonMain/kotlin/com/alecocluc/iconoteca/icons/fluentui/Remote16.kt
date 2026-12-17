package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Remote16: ImageVector
    get() {
        if (_Remote16 != null) {
            return _Remote16!!
        }
        _Remote16 = ImageVector.Builder(
            name = "Remote16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.8f, 3.26f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.1f, -1.02f)
                lineToRelative(-4f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.02f)
                lineToRelative(4f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.1f, -1.02f)
                lineTo(10.28f, 7f)
                lineToRelative(3.52f, -3.74f)
                close()
                moveToRelative(-10.5f, 0.98f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.1f, 1.02f)
                lineTo(5.72f, 9f)
                lineTo(2.2f, 12.74f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.1f, 1.02f)
                lineToRelative(4f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.02f)
                lineToRelative(-4f, -4.25f)
                close()
            }
        }.build()
        return _Remote16!!
    }

@Suppress("ObjectPropertyName")
private var _Remote16: ImageVector? = null
