package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUp16: ImageVector
    get() {
        if (_ArrowUp16 != null) {
            return _ArrowUp16!!
        }
        _ArrowUp16 = ImageVector.Builder(
            name = "ArrowUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.46f)
                lineTo(4.31f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.12f, -1f)
                lineTo(7.44f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.12f, 0f)
                lineToRelative(4.25f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.12f, 1f)
                lineTo(8.75f, 4.46f)
                verticalLineToRelative(8.79f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _ArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp16: ImageVector? = null
