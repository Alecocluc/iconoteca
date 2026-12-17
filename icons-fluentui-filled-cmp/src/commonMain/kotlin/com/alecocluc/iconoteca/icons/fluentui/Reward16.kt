package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Reward16: ImageVector
    get() {
        if (_Reward16 != null) {
            return _Reward16!!
        }
        _Reward16 = ImageVector.Builder(
            name = "Reward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(1.2f)
                curveToRelative(0f, 0.51f, 0.27f, 1f, 0.71f, 1.27f)
                lineToRelative(3.87f, 2.39f)
                arcToRelative(3f, 3f, 0f, true, false, 2.84f, 0f)
                lineToRelative(3.87f, -2.4f)
                curveToRelative(0.44f, -0.26f, 0.71f, -0.75f, 0.71f, -1.27f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(6f, 6.83f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.83f)
                lineTo(8.26f, 7.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.52f, 0f)
                lineTo(6f, 6.83f)
                close()
                moveTo(8f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _Reward16!!
    }

@Suppress("ObjectPropertyName")
private var _Reward16: ImageVector? = null
