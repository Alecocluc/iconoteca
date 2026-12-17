package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUndo28: ImageVector
    get() {
        if (_ArrowUndo28 != null) {
            return _ArrowUndo28!!
        }
        _ArrowUndo28 = ImageVector.Builder(
            name = "ArrowUndo28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.56f, 10.5f)
                lineToRelative(5.34f, -5.35f)
                arcToRelative(5.63f, 5.63f, 0f, false, true, 7.95f, 7.95f)
                lineTo(9.22f, 24.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(11.63f, -11.62f)
                arcTo(7.12f, 7.12f, 0f, true, false, 11.84f, 4.1f)
                lineTo(6.5f, 9.44f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.7f)
                close()
            }
        }.build()
        return _ArrowUndo28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo28: ImageVector? = null
