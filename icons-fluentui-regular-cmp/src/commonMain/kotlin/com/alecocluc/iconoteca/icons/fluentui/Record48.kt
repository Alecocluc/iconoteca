package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Record48: ImageVector
    get() {
        if (_Record48 != null) {
            return _Record48!!
        }
        _Record48 = ImageVector.Builder(
            name = "Record48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 37f)
                arcToRelative(13f, 13f, 0f, true, false, 0f, -26f)
                arcToRelative(13f, 13f, 0f, false, false, 0f, 26f)
                close()
                moveToRelative(0f, -33f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, -35f, 0f)
                close()
            }
        }.build()
        return _Record48!!
    }

@Suppress("ObjectPropertyName")
private var _Record48: ImageVector? = null
