package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Accessibility20: ImageVector
    get() {
        if (_Accessibility20 != null) {
            return _Accessibility20!!
        }
        _Accessibility20 = ImageVector.Builder(
            name = "Accessibility20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(5.47f, 4.15f)
                curveToRelative(-0.88f, -0.4f, -1.92f, 0f, -2.32f, 0.88f)
                curveToRelative(-0.4f, 0.88f, 0f, 1.92f, 0.88f, 2.31f)
                lineTo(6.7f, 8.53f)
                curveToRelative(0.18f, 0.08f, 0.3f, 0.26f, 0.3f, 0.46f)
                verticalLineToRelative(1.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, 0.19f)
                lineToRelative(-1.84f, 4.55f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.25f, 1.32f)
                lineToRelative(1.4f, -3.46f)
                curveToRelative(0.08f, -0.21f, 0.38f, -0.21f, 0.46f, 0f)
                lineToRelative(1.4f, 3.46f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.24f, -1.32f)
                lineToRelative(-1.83f, -4.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, -0.19f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.2f, 0.12f, -0.38f, 0.3f, -0.46f)
                lineToRelative(2.67f, -1.19f)
                curveToRelative(0.88f, -0.4f, 1.28f, -1.43f, 0.88f, -2.31f)
                arcToRelative(1.76f, 1.76f, 0f, false, false, -2.32f, -0.88f)
                lineToRelative(-1.28f, 0.57f)
                curveToRelative(-0.24f, 0.1f, -0.42f, 0.3f, -0.52f, 0.52f)
                arcToRelative(3f, 3f, 0f, false, true, -5.46f, 0f)
                curveToRelative(-0.1f, -0.21f, -0.28f, -0.41f, -0.52f, -0.52f)
                lineToRelative(-1.28f, -0.57f)
                close()
            }
        }.build()
        return _Accessibility20!!
    }

@Suppress("ObjectPropertyName")
private var _Accessibility20: ImageVector? = null
