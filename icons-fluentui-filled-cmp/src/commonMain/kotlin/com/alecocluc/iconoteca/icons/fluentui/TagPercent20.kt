package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagPercent20: ImageVector
    get() {
        if (_TagPercent20 != null) {
            return _TagPercent20!!
        }
        _TagPercent20 = ImageVector.Builder(
            name = "TagPercent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4.03f)
                arcToRelative(2f, 2f, 0f, false, false, -1.98f, -2f)
                lineTo(11.12f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.42f, 0.59f)
                lineTo(3.02f, 9.25f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(4.95f, 4.95f)
                arcToRelative(2f, 2f, 0f, false, false, 1.95f, 0.51f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.8f, -7.5f)
                arcToRelative(2f, 2f, 0f, false, false, 0.3f, -1.06f)
                lineTo(18f, 4.03f)
                close()
                moveTo(14f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(5f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(11.5f, 13f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(5.35f, -0.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(16.5f, 15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _TagPercent20!!
    }

@Suppress("ObjectPropertyName")
private var _TagPercent20: ImageVector? = null
