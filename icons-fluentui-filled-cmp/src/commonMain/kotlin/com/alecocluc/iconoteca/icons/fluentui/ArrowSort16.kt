package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSort16: ImageVector
    get() {
        if (_ArrowSort16 != null) {
            return _ArrowSort16!!
        }
        _ArrowSort16 = ImageVector.Builder(
            name = "ArrowSort16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.73f, 13.79f)
                curveToRelative(0.29f, 0.28f, 0.75f, 0.28f, 1.04f, 0f)
                lineToRelative(2.75f, -2.65f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.04f, -1.08f)
                lineTo(12f, 11.49f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(8.74f)
                lineToRelative(-1.48f, -1.43f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.04f, 1.08f)
                lineToRelative(2.75f, 2.65f)
                close()
                moveTo(5.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(1.47f, 4.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineTo(4f, 4.56f)
                verticalLineToRelative(8.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(4.56f)
                lineToRelative(1.47f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(5.28f, 2.22f)
                close()
            }
        }.build()
        return _ArrowSort16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSort16: ImageVector? = null
