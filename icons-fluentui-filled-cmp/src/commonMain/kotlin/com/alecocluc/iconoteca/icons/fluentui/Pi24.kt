package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pi24: ImageVector
    get() {
        if (_Pi24 != null) {
            return _Pi24!!
        }
        _Pi24 = ImageVector.Builder(
            name = "Pi24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(15.25f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(17f)
                verticalLineToRelative(10.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2f, 1.42f)
                lineToRelative(0.16f, -0.06f)
                arcToRelative(1f, 1f, 0f, true, true, 0.68f, 1.88f)
                lineToRelative(-0.16f, 0.06f)
                arcTo(3.5f, 3.5f, 0f, false, true, 15f, 16.7f)
                verticalLineTo(6f)
                horizontalLineTo(9.98f)
                arcToRelative(53.9f, 53.9f, 0f, false, true, -0.36f, 4.21f)
                arcToRelative(45.04f, 45.04f, 0f, false, true, -1.93f, 9.12f)
                arcToRelative(1f, 1f, 0f, true, true, -1.88f, -0.66f)
                arcToRelative(43.1f, 43.1f, 0f, false, false, 1.82f, -8.7f)
                arcTo(65.6f, 65.6f, 0f, false, false, 7.98f, 6f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _Pi24!!
    }

@Suppress("ObjectPropertyName")
private var _Pi24: ImageVector? = null
