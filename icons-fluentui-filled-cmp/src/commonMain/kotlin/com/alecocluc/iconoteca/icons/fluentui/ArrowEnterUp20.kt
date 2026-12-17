package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowEnterUp20: ImageVector
    get() {
        if (_ArrowEnterUp20 != null) {
            return _ArrowEnterUp20!!
        }
        _ArrowEnterUp20 = ImageVector.Builder(
            name = "ArrowEnterUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.8f, 2.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.1f, 0f)
                lineToRelative(-4f, 4.25f)
                arcTo(0.75f, 0.75f, 0f, true, false, 4.8f, 7.5f)
                lineToRelative(2.7f, -2.87f)
                verticalLineToRelative(10.11f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(4.65f)
                lineToRelative(2.7f, 2.86f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.1f, -1.02f)
                lineToRelative(-4f, -4.25f)
                close()
            }
        }.build()
        return _ArrowEnterUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowEnterUp20: ImageVector? = null
