package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandPoint16: ImageVector
    get() {
        if (_HandPoint16 != null) {
            return _HandPoint16!!
        }
        _HandPoint16 = ImageVector.Builder(
            name = "HandPoint16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4.2f)
                lineToRelative(-0.63f, -0.27f)
                arcTo(3.5f, 3.5f, 0f, false, false, 1.2f, 7.97f)
                arcToRelative(0.88f, 0.88f, 0f, false, false, 0.34f, 1.35f)
                curveToRelative(2f, 0.88f, 3.2f, 1.6f, 3.98f, 2.27f)
                arcToRelative(5.14f, 5.14f, 0f, false, true, 1.44f, 1.91f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.6f, 1.47f)
                lineToRelative(2.07f, -0.28f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.1f, -1.87f)
                lineToRelative(0.68f, -2.73f)
                curveToRelative(0.5f, -2f, -0.83f, -4f, -2.86f, -4.3f)
                lineTo(10f, 5.54f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _HandPoint16!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint16: ImageVector? = null
