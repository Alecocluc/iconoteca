package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FStop20: ImageVector
    get() {
        if (_FStop20 != null) {
            return _FStop20!!
        }
        _FStop20 = ImageVector.Builder(
            name = "FStop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.08f, 5.68f)
                curveToRelative(0.28f, -1.63f, 2f, -2.58f, 3.53f, -1.95f)
                lineToRelative(0.36f, 0.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.56f, -1.38f)
                lineToRelative(-0.36f, -0.15f)
                arcTo(4.08f, 4.08f, 0f, false, false, 9.6f, 5.43f)
                lineTo(9f, 9f)
                horizontalLineTo(5.74f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(2.98f)
                lineToRelative(-0.5f, 2.96f)
                arcToRelative(2.58f, 2.58f, 0f, false, true, -3.92f, 1.75f)
                lineToRelative(-0.16f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.8f, 1.27f)
                lineToRelative(0.16f, 0.1f)
                curveToRelative(2.46f, 1.55f, 5.7f, 0.1f, 6.2f, -2.77f)
                lineToRelative(0.55f, -3.21f)
                horizontalLineToRelative(2.99f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-2.74f)
                lineToRelative(0.57f, -3.32f)
                close()
            }
        }.build()
        return _FStop20!!
    }

@Suppress("ObjectPropertyName")
private var _FStop20: ImageVector? = null
