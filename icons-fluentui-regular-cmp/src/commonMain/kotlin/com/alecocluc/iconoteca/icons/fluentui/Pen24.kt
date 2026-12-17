package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pen24: ImageVector
    get() {
        if (_Pen24 != null) {
            return _Pen24!!
        }
        _Pen24 = ImageVector.Builder(
            name = "Pen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.95f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, -5.06f, 0f)
                lineTo(3.94f, 15f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.82f, 1.48f)
                lineToRelative(-1.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, 0.9f)
                lineToRelative(4.6f, -1.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 9f, 20.06f)
                lineToRelative(10f, -10f)
                curveToRelative(0.68f, 0.68f, 0.68f, 1.79f, 0f, 2.47f)
                lineToRelative(-1.79f, 1.78f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.79f, -1.78f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -4.59f)
                lineToRelative(0.9f, -0.9f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, 0f, -5.05f)
                close()
                moveToRelative(-4f, 1.06f)
                arcToRelative(2.08f, 2.08f, 0f, true, true, 2.94f, 2.94f)
                lineTo(7.94f, 19f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -0.76f, 0.43f)
                lineToRelative(-3.42f, 0.8f)
                lineToRelative(0.82f, -3.4f)
                curveToRelative(0.06f, -0.3f, 0.21f, -0.56f, 0.42f, -0.77f)
                lineTo(16.95f, 4.1f)
                close()
            }
        }.build()
        return _Pen24!!
    }

@Suppress("ObjectPropertyName")
private var _Pen24: ImageVector? = null
