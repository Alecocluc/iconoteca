package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenOff24: ImageVector
    get() {
        if (_PenOff24 != null) {
            return _PenOff24!!
        }
        _PenOff24 = ImageVector.Builder(
            name = "PenOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.94f, 10f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(14f, 15.06f)
                lineToRelative(-5f, 5f)
                curveToRelative(-0.4f, 0.4f, -0.92f, 0.7f, -1.48f, 0.82f)
                lineToRelative(-4.6f, 1.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, -0.9f)
                lineToRelative(1.1f, -4.6f)
                arcTo(3.1f, 3.1f, 0f, false, true, 3.94f, 15f)
                lineToRelative(5f, -5f)
                close()
                moveToRelative(4f, 4f)
                lineTo(10f, 11.06f)
                lineToRelative(-5f, 5f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -0.42f, 0.76f)
                lineToRelative(-0.82f, 3.42f)
                lineToRelative(3.42f, -0.81f)
                curveToRelative(0.29f, -0.07f, 0.55f, -0.22f, 0.76f, -0.43f)
                lineToRelative(5f, -5f)
                close()
                moveToRelative(6.95f, -6.95f)
                lineToRelative(-4.83f, 4.83f)
                lineToRelative(1.06f, 1.06f)
                lineTo(19f, 10.06f)
                curveToRelative(0.68f, 0.68f, 0.68f, 1.79f, 0f, 2.47f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(1.64f, -1.64f)
                arcTo(3.25f, 3.25f, 0f, false, false, 20.07f, 9f)
                lineToRelative(0.9f, -0.9f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, -5.07f, -5.05f)
                lineToRelative(-4.83f, 4.83f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(2.08f, 2.08f, 0f, true, true, 2.94f, 2.94f)
                close()
            }
        }.build()
        return _PenOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PenOff24: ImageVector? = null
