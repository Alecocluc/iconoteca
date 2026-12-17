package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EraserSmall24: ImageVector
    get() {
        if (_EraserSmall24 != null) {
            return _EraserSmall24!!
        }
        _EraserSmall24 = ImageVector.Builder(
            name = "EraserSmall24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.65f, 2.64f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.2f, 0.02f)
                lineToRelative(4.9f, 5f)
                curveToRelative(0.86f, 0.89f, 0.86f, 2.3f, 0f, 3.17f)
                lineToRelative(-2.26f, 2.28f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, -5.37f, 5.42f)
                lineToRelative(-1.79f, 1.8f)
                curveToRelative(-0.87f, 0.89f, -2.29f, 0.9f, -3.17f, 0.03f)
                lineToRelative(-5.1f, -5.01f)
                curveToRelative(-0.9f, -0.88f, -0.9f, -2.32f, 0f, -3.2f)
                lineToRelative(9.6f, -9.51f)
                close()
                moveTo(4.11f, 13.2f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.78f, 0f, 1.07f)
                lineToRelative(5.1f, 5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(1.47f, -1.48f)
                lineToRelative(-6.1f, -6.1f)
                lineTo(4.1f, 13.2f)
                close()
                moveTo(17.5f, 21f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
            }
        }.build()
        return _EraserSmall24!!
    }

@Suppress("ObjectPropertyName")
private var _EraserSmall24: ImageVector? = null
