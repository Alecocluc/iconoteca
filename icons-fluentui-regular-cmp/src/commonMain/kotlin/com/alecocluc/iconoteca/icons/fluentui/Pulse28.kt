package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pulse28: ImageVector
    get() {
        if (_Pulse28 != null) {
            return _Pulse28!!
        }
        _Pulse28 = ImageVector.Builder(
            name = "Pulse28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.02f, 3f)
                curveToRelative(0.35f, 0.01f, 0.64f, 0.25f, 0.71f, 0.59f)
                lineToRelative(3.9f, 17.79f)
                lineTo(18.8f, 8.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.43f, 0.03f)
                lineToRelative(1.35f, 4.95f)
                horizontalLineToRelative(3.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.72f, -0.55f)
                lineToRelative(-0.84f, -3.07f)
                lineToRelative(-4.23f, 13.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.44f, -0.07f)
                lineTo(9.9f, 6.81f)
                lineToRelative(-2.18f, 7.65f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 15f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.68f)
                lineToRelative(2.85f, -9.96f)
                curveToRelative(0.1f, -0.33f, 0.4f, -0.55f, 0.74f, -0.54f)
                close()
            }
        }.build()
        return _Pulse28!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse28: ImageVector? = null
