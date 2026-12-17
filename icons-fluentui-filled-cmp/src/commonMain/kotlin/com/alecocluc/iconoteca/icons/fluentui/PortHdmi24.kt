package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PortHdmi24: ImageVector
    get() {
        if (_PortHdmi24 != null) {
            return _PortHdmi24!!
        }
        _PortHdmi24 = ImageVector.Builder(
            name = "PortHdmi24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.41f, 11.41f)
                lineToRelative(-2.82f, -2.82f)
                arcTo(2f, 2f, 0f, false, false, 17.17f, 8f)
                horizontalLineTo(6.83f)
                arcToRelative(2f, 2f, 0f, false, false, -1.42f, 0.59f)
                lineToRelative(-2.82f, 2.82f)
                arcTo(2f, 2f, 0f, false, false, 2f, 12.83f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1.17f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                close()
                moveTo(17f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.75f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(8.5f)
                arcTo(0.76f, 0.76f, 0f, false, true, 17f, 12f)
                close()
            }
        }.build()
        return _PortHdmi24!!
    }

@Suppress("ObjectPropertyName")
private var _PortHdmi24: ImageVector? = null
