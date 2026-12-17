package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cloud48: ImageVector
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
                moveTo(24f, 11.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -9.5f, 9.72f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, 1.28f)
                horizontalLineTo(11.5f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(25f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, -1.28f)
                verticalLineTo(21f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -9.5f, -9.5f)
                close()
                moveTo(12.04f, 20f)
                arcToRelative(12f, 12f, 0f, false, true, 23.92f, 0f)
                horizontalLineToRelative(0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, 17f)
                horizontalLineToRelative(-25f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, -17f)
                horizontalLineToRelative(0.54f)
                close()
            }
        }.build()
        return _Cloud48!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud48: ImageVector? = null
