package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Warning24: ImageVector
    get() {
        if (_Warning24 != null) {
            return _Warning24!!
        }
        _Warning24 = ImageVector.Builder(
            name = "Warning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.14f, 3.7f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.72f, 0f)
                lineToRelative(6.74f, 12.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.86f, 4.8f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.86f, -4.8f)
                lineTo(9.14f, 3.7f)
                close()
                moveTo(12f, 15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(0f, -7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-4.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 12f, 7.5f)
                close()
            }
        }.build()
        return _Warning24!!
    }

@Suppress("ObjectPropertyName")
private var _Warning24: ImageVector? = null
