package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatCheckmark24: ImageVector
    get() {
        if (_ChatCheckmark24 != null) {
            return _ChatCheckmark24!!
        }
        _ChatCheckmark24 = ImageVector.Builder(
            name = "ChatCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, -4.59f, 18.89f)
                lineTo(3.6f, 21.96f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.54f, -1.55f)
                lineTo(3.1f, 16.6f)
                arcTo(10f, 10f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -7.43f, 12.64f)
                lineToRelative(0.15f, 0.27f)
                lineToRelative(-1.1f, 3.98f)
                lineToRelative(3.98f, -1.11f)
                lineToRelative(0.27f, 0.15f)
                arcTo(8.5f, 8.5f, 0f, true, false, 12f, 3.5f)
                close()
                moveToRelative(3.22f, 5.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(1.97f, 1.97f)
                lineToRelative(4.47f, -4.47f)
                close()
            }
        }.build()
        return _ChatCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCheckmark24: ImageVector? = null
