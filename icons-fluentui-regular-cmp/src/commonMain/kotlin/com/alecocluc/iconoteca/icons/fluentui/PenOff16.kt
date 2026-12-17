package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenOff16: ImageVector
    get() {
        if (_PenOff16 != null) {
            return _PenOff16!!
        }
        _PenOff16 = ImageVector.Builder(
            name = "PenOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 9.7f)
                lineToRelative(5.15f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6.29f, 7f)
                lineTo(3.34f, 9.95f)
                curveToRelative(-0.18f, 0.19f, -0.32f, 0.4f, -0.4f, 0.65f)
                lineToRelative(-0.91f, 2.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.63f)
                lineToRelative(2.74f, -0.91f)
                curveToRelative(0.24f, -0.08f, 0.46f, -0.22f, 0.65f, -0.4f)
                lineTo(9f, 9.71f)
                close()
                moveTo(8.3f, 9f)
                lineToRelative(-2.96f, 2.95f)
                arcToRelative(0.65f, 0.65f, 0f, false, true, -0.26f, 0.16f)
                lineToRelative(-1.79f, 0.6f)
                lineToRelative(0.6f, -1.8f)
                curveToRelative(0.03f, -0.09f, 0.08f, -0.18f, 0.16f, -0.25f)
                lineTo(7f, 7.71f)
                lineTo(8.3f, 9f)
                close()
                moveToRelative(3.33f, -3.34f)
                lineTo(9.71f, 7.6f)
                lineToRelative(0.7f, 0.7f)
                lineTo(12f, 6.71f)
                lineToRelative(0.26f, 0.26f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-1.05f, 1.06f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(1.06f, -1.05f)
                curveToRelative(0.68f, -0.69f, 0.68f, -1.8f, 0f, -2.48f)
                lineTo(12.71f, 6f)
                lineToRelative(0.73f, -0.73f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -2.7f, -2.71f)
                lineTo(7.7f, 5.59f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(3.03f, -3.02f)
                arcToRelative(0.91f, 0.91f, 0f, true, true, 1.3f, 1.3f)
                lineToRelative(-1.08f, 1.06f)
                arcToRelative(0.46f, 0.46f, 0f, false, false, -0.03f, 0.03f)
                close()
            }
        }.build()
        return _PenOff16!!
    }

@Suppress("ObjectPropertyName")
private var _PenOff16: ImageVector? = null
