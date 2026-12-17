package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagPercent16: ImageVector
    get() {
        if (_TagPercent16 != null) {
            return _TagPercent16!!
        }
        _TagPercent16 = ImageVector.Builder(
            name = "TagPercent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.59f, 6.31f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 0f, 2.83f)
                lineToRelative(3.3f, 3.28f)
                arcToRelative(2f, 2f, 0f, false, false, 0.63f, 0.42f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.46f, -7.25f)
                lineTo(13f, 3.01f)
                arcTo(2f, 2f, 0f, false, false, 10.99f, 1f)
                lineToRelative(-3.25f, 0.01f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.22f, -1.41f, 0.59f)
                lineTo(1.59f, 6.3f)
                close()
                moveTo(10f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(5f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(7.5f, 9f)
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
                moveTo(12.5f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _TagPercent16!!
    }

@Suppress("ObjectPropertyName")
private var _TagPercent16: ImageVector? = null
