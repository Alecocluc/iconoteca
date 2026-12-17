package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dismiss16: ImageVector
    get() {
        if (_Dismiss16 != null) {
            return _Dismiss16!!
        }
        _Dismiss16 = ImageVector.Builder(
            name = "Dismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.59f, 2.72f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                lineTo(8f, 7.29f)
                lineToRelative(4.65f, -4.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(8.71f, 8f)
                lineToRelative(4.64f, 4.65f)
                curveToRelative(0.18f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.06f)
                lineToRelative(-0.07f, -0.06f)
                lineTo(8f, 8.71f)
                lineToRelative(-4.65f, 4.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(7.29f, 8f)
                lineTo(2.65f, 3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.06f, -0.63f)
                lineToRelative(0.06f, -0.07f)
                lineToRelative(-0.06f, 0.07f)
                close()
            }
        }.build()
        return _Dismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss16: ImageVector? = null
