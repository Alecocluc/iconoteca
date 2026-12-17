package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Connected28: ImageVector
    get() {
        if (_Connected28 != null) {
            return _Connected28!!
        }
        _Connected28 = ImageVector.Builder(
            name = "Connected28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.5f, 2f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.89f, 6.45f)
                lineToRelative(-3.66f, 3.66f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, 0f, 3.78f)
                lineToRelative(3.66f, 3.66f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-3.66f, -3.66f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -3.78f, 0f)
                lineTo(8.45f, 20.6f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.66f, -3.66f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, 0f, -3.78f)
                lineTo(7.4f, 8.45f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(3.66f, 3.66f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, 3.78f, 0f)
                lineToRelative(3.66f, -3.66f)
                arcTo(3.5f, 3.5f, 0f, false, true, 22.5f, 2f)
                close()
                moveToRelative(-17f, 18.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(17f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(14f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(5.5f, 3.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(17f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _Connected28!!
    }

@Suppress("ObjectPropertyName")
private var _Connected28: ImageVector? = null
