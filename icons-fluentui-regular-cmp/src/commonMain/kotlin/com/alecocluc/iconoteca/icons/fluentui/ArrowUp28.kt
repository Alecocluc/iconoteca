package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUp28: ImageVector
    get() {
        if (_ArrowUp28 != null) {
            return _ArrowUp28!!
        }
        _ArrowUp28 = ImageVector.Builder(
            name = "ArrowUp28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.21f, 12.73f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.08f, 1.04f)
                lineToRelative(7.96f, -8.27f)
                verticalLineToRelative(18.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineTo(5.5f)
                lineToRelative(7.96f, 8.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.08f, -1.04f)
                lineTo(14.72f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.44f, 0f)
                lineToRelative(-9.07f, 9.43f)
                close()
            }
        }.build()
        return _ArrowUp28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp28: ImageVector? = null
