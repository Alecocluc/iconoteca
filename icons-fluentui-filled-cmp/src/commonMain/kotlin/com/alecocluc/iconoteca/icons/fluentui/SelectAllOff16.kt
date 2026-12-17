package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SelectAllOff16: ImageVector
    get() {
        if (_SelectAllOff16 != null) {
            return _SelectAllOff16!!
        }
        _SelectAllOff16 = ImageVector.Builder(
            name = "SelectAllOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 12f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(7f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(4.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 13f, 9.5f)
                verticalLineTo(4f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(3.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 14f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _SelectAllOff16!!
    }

@Suppress("ObjectPropertyName")
private var _SelectAllOff16: ImageVector? = null
