package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallEnd16: ImageVector
    get() {
        if (_CallEnd16 != null) {
            return _CallEnd16!!
        }
        _CallEnd16 = ImageVector.Builder(
            name = "CallEnd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.83f, 9.7f)
                lineToRelative(0.13f, -0.75f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -0.7f, -2.07f)
                curveTo(12.87f, 5.62f, 10.73f, 5f, 7.82f, 5f)
                curveToRelative(-2.91f, 0f, -5f, 0.64f, -6.24f, 1.9f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, -0.5f, 2.07f)
                lineToRelative(0.21f, 0.75f)
                curveToRelative(0.2f, 0.7f, 0.89f, 1.18f, 1.6f, 1.1f)
                lineToRelative(1.42f, -0.14f)
                curveToRelative(0.61f, -0.07f, 1.1f, -0.52f, 1.2f, -1.13f)
                lineToRelative(0.27f, -1.6f)
                arcToRelative(5.49f, 5.49f, 0f, false, true, 4.36f, -0.14f)
                lineToRelative(0.45f, 1.72f)
                curveToRelative(0.15f, 0.61f, 0.69f, 1.07f, 1.31f, 1.14f)
                lineToRelative(1.43f, 0.14f)
                curveToRelative(0.72f, 0.07f, 1.36f, -0.4f, 1.49f, -1.1f)
                close()
            }
        }.build()
        return _CallEnd16!!
    }

@Suppress("ObjectPropertyName")
private var _CallEnd16: ImageVector? = null
