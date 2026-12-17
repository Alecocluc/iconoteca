package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Payment28: ImageVector
    get() {
        if (_Payment28 != null) {
            return _Payment28!!
        }
        _Payment28 = ImageVector.Builder(
            name = "Payment28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 8.75f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(-0.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 5f)
                horizontalLineTo(5.75f)
                close()
                moveTo(2f, 19.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(8.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 23f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
                close()
                moveToRelative(16.25f, -2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Payment28!!
    }

@Suppress("ObjectPropertyName")
private var _Payment28: ImageVector? = null
