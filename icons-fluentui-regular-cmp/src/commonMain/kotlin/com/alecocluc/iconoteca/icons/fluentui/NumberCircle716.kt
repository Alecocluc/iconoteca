package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle716: ImageVector
    get() {
        if (_NumberCircle716 != null) {
            return _NumberCircle716!!
        }
        _NumberCircle716 = ImageVector.Builder(
            name = "NumberCircle716",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(6f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveTo(6f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(12.96f, 12.96f, 0f, false, false, -2f, 4.91f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0.18f)
                arcToRelative(11.8f, 11.8f, 0f, false, true, 2.36f, -5.24f)
                lineToRelative(0.01f, -0.02f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 5f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _NumberCircle716!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle716: ImageVector? = null
