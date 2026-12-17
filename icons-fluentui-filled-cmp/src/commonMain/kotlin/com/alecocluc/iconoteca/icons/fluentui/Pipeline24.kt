package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pipeline24: ImageVector
    get() {
        if (_Pipeline24 != null) {
            return _Pipeline24!!
        }
        _Pipeline24 = ImageVector.Builder(
            name = "Pipeline24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(6f)
                close()
                moveToRelative(16f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(6f)
                close()
                moveToRelative(-1.5f, 0f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(9f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Pipeline24!!
    }

@Suppress("ObjectPropertyName")
private var _Pipeline24: ImageVector? = null
