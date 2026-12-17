package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cloud48: ImageVector
    get() {
        if (_Cloud48 != null) {
            return _Cloud48!!
        }
        _Cloud48 = ImageVector.Builder(
            name = "Cloud48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 9f)
                arcToRelative(12f, 12f, 0f, false, false, -11.96f, 11f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 17f)
                horizontalLineToRelative(25f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                horizontalLineToRelative(-0.54f)
                arcTo(12f, 12f, 0f, false, false, 24f, 9f)
                close()
            }
        }.build()
        return _Cloud48!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud48: ImageVector? = null
