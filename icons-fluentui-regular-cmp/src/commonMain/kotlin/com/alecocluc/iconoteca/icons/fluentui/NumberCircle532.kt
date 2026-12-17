package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle532: ImageVector
    get() {
        if (_NumberCircle532 != null) {
            return _NumberCircle532!!
        }
        _NumberCircle532 = ImageVector.Builder(
            name = "NumberCircle532",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.9f)
                lineToRelative(-0.5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.01f, 1.1f)
                horizontalLineToRelative(0.13f)
                arcToRelative(133.97f, 133.97f, 0f, false, true, 2.6f, 0f)
                arcToRelative(3f, 3f, 0f, true, true, -2.35f, 4.5f)
                arcToRelative(1f, 1f, 0f, true, false, -1.72f, 1f)
                arcToRelative(5f, 5f, 0f, true, false, 4.11f, -7.5f)
                arcToRelative(62.74f, 62.74f, 0f, false, false, -1.68f, 0f)
                lineToRelative(0.3f, -3f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _NumberCircle532!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle532: ImageVector? = null
