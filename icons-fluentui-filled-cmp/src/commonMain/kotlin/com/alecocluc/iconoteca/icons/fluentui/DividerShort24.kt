package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DividerShort24: ImageVector
    get() {
        if (_DividerShort24 != null) {
            return _DividerShort24!!
        }
        _DividerShort24 = ImageVector.Builder(
            name = "DividerShort24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 5f)
                verticalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
        }.build()
        return _DividerShort24!!
    }

@Suppress("ObjectPropertyName")
private var _DividerShort24: ImageVector? = null
