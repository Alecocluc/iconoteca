package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.XboxController16: ImageVector
    get() {
        if (_XboxController16 != null) {
            return _XboxController16!!
        }
        _XboxController16 = ImageVector.Builder(
            name = "XboxController16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.68f, 3.54f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -1.15f, 0.14f)
                arcToRelative(10f, 10f, 0f, false, false, -0.22f, 0.12f)
                curveToRelative(-0.25f, 0.13f, -0.51f, 0.2f, -0.78f, 0.2f)
                horizontalLineTo(7.46f)
                curveToRelative(-0.26f, 0f, -0.53f, -0.07f, -0.78f, -0.2f)
                arcToRelative(10f, 10f, 0f, false, false, -0.22f, -0.12f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -1.15f, -0.14f)
                lineToRelative(-0.82f, 0.15f)
                arcToRelative(2f, 2f, 0f, false, false, -1.4f, 1.06f)
                curveTo(2.12f, 6.62f, 1.4f, 8.16f, 1.11f, 9.47f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 0.76f, 3.56f)
                curveToRelative(0.57f, 0.7f, 1.56f, 0.56f, 2.08f, -0.02f)
                lineToRelative(1.28f, -1.48f)
                curveToRelative(0.29f, -0.34f, 0.7f, -0.53f, 1.14f, -0.53f)
                horizontalLineToRelative(3.23f)
                curveToRelative(0.44f, 0f, 0.86f, 0.2f, 1.14f, 0.53f)
                lineTo(12.04f, 13f)
                curveToRelative(0.51f, 0.58f, 1.5f, 0.72f, 2.08f, 0.02f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 0.75f, -3.56f)
                curveToRelative(-0.28f, -1.31f, -1f, -2.85f, -1.96f, -4.72f)
                arcToRelative(2f, 2f, 0f, false, false, -1.4f, -1.06f)
                lineToRelative(-0.83f, -0.15f)
                close()
                moveTo(8f, 7.5f)
                arcTo(0.75f, 0.75f, 0f, true, true, 8f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _XboxController16!!
    }

@Suppress("ObjectPropertyName")
private var _XboxController16: ImageVector? = null
