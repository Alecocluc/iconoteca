package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Payment16: ImageVector
    get() {
        if (_Payment16 != null) {
            return _Payment16!!
        }
        _Payment16 = ImageVector.Builder(
            name = "Payment16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(15f, 7f)
                horizontalLineTo(1f)
                verticalLineToRelative(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(7f)
                close()
                moveToRelative(-4.5f, 3f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _Payment16!!
    }

@Suppress("ObjectPropertyName")
private var _Payment16: ImageVector? = null
