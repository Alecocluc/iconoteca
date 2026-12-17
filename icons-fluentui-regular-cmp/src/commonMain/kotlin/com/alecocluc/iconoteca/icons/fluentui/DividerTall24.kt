package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DividerTall24: ImageVector
    get() {
        if (_DividerTall24 != null) {
            return _DividerTall24!!
        }
        _DividerTall24 = ImageVector.Builder(
            name = "DividerTall24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.25f, 2.75f)
                verticalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                close()
            }
        }.build()
        return _DividerTall24!!
    }

@Suppress("ObjectPropertyName")
private var _DividerTall24: ImageVector? = null
