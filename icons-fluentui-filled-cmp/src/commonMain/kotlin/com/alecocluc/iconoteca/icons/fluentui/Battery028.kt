package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Battery028: ImageVector
    get() {
        if (_Battery028 != null) {
            return _Battery028!!
        }
        _Battery028 = ImageVector.Builder(
            name = "Battery028",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 7f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 10.75f)
                verticalLineToRelative(6.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 24f, 17.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 20.25f, 7f)
                horizontalLineTo(5.75f)
                close()
            }
        }.build()
        return _Battery028!!
    }

@Suppress("ObjectPropertyName")
private var _Battery028: ImageVector? = null
