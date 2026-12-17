package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cloud28: ImageVector
    get() {
        if (_Cloud28 != null) {
            return _Cloud28!!
        }
        _Cloud28 = ImageVector.Builder(
            name = "Cloud28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5f)
                arcToRelative(7f, 7f, 0f, false, false, -6.93f, 6.02f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(13f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.43f, -10.98f)
                arcTo(7f, 7f, 0f, false, false, 14f, 5f)
                close()
            }
        }.build()
        return _Cloud28!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud28: ImageVector? = null
