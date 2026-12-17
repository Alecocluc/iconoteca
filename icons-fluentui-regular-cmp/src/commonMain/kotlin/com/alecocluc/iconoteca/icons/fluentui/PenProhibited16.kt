package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenProhibited16: ImageVector
    get() {
        if (_PenProhibited16 != null) {
            return _PenProhibited16!!
        }
        _PenProhibited16 = ImageVector.Builder(
            name = "PenProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.73f, 1.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 2.71f, 2.7f)
                lineToRelative(-0.84f, 0.85f)
                arcToRelative(5.53f, 5.53f, 0f, false, false, -1.31f, -0.1f)
                lineToRelative(1.44f, -1.45f)
                arcToRelative(0.91f, 0.91f, 0f, true, false, -1.29f, -1.3f)
                lineToRelative(-7.4f, 7.4f)
                arcToRelative(0.65f, 0.65f, 0f, false, false, -0.15f, 0.26f)
                lineToRelative(-0.6f, 1.79f)
                lineToRelative(1.8f, -0.6f)
                curveToRelative(0.09f, -0.03f, 0.18f, -0.08f, 0.25f, -0.16f)
                lineTo(5f, 10.3f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, 0.11f, 1.3f)
                lineToRelative(-0.06f, 0.07f)
                curveToRelative(-0.19f, 0.18f, -0.4f, 0.32f, -0.65f, 0.4f)
                lineToRelative(-2.74f, 0.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.91f, -2.74f)
                curveToRelative(0.08f, -0.24f, 0.22f, -0.46f, 0.4f, -0.65f)
                lineToRelative(7.4f, -7.39f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                curveToRelative(0f, 0.79f, 0.26f, 1.51f, 0.7f, 2.1f)
                lineToRelative(4.9f, -4.9f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7f, 10.5f)
                close()
                moveToRelative(3.5f, 3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.8f, -5.6f)
                lineToRelative(-4.9f, 4.9f)
                curveToRelative(0.59f, 0.44f, 1.31f, 0.7f, 2.1f, 0.7f)
                close()
            }
        }.build()
        return _PenProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _PenProhibited16: ImageVector? = null
