package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDown24: ImageVector
    get() {
        if (_ArrowDown24 != null) {
            return _ArrowDown24!!
        }
        _ArrowDown24 = ImageVector.Builder(
            name = "ArrowDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.8f, 13.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.1f, -1.04f)
                lineToRelative(-5.95f, 6.25f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(14.73f)
                lineTo(5.3f, 12.23f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.1f, 1.04f)
                lineToRelative(7.08f, 7.42f)
                arcToRelative(1f, 1f, 0f, false, false, 1.44f, 0f)
                lineToRelative(7.07f, -7.42f)
                close()
            }
        }.build()
        return _ArrowDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown24: ImageVector? = null
