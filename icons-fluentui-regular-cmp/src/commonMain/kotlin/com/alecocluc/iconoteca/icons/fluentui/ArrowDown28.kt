package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDown28: ImageVector
    get() {
        if (_ArrowDown28 != null) {
            return _ArrowDown28!!
        }
        _ArrowDown28 = ImageVector.Builder(
            name = "ArrowDown28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.8f, 15.27f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.09f, -1.04f)
                lineToRelative(-7.96f, 8.27f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(22.5f)
                lineTo(5.3f, 14.23f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, 1.04f)
                lineToRelative(9.07f, 9.42f)
                arcToRelative(1f, 1f, 0f, false, false, 1.44f, 0f)
                lineToRelative(9.07f, -9.42f)
                close()
            }
        }.build()
        return _ArrowDown28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown28: ImageVector? = null
