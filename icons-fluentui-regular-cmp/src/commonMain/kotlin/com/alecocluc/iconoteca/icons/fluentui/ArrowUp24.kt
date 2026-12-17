package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUp24: ImageVector
    get() {
        if (_ArrowUp24 != null) {
            return _ArrowUp24!!
        }
        _ArrowUp24 = ImageVector.Builder(
            name = "ArrowUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.2f, 10.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.1f, 1.04f)
                lineToRelative(5.95f, -6.25f)
                verticalLineToRelative(14.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.52f)
                lineToRelative(5.95f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.1f, -1.04f)
                lineToRelative(-7.08f, -7.42f)
                arcToRelative(1f, 1f, 0f, false, false, -1.44f, 0f)
                lineTo(4.2f, 10.73f)
                close()
            }
        }.build()
        return _ArrowUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp24: ImageVector? = null
