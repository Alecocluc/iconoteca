package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cut32: ImageVector
    get() {
        if (_Cut32 != null) {
            return _Cut32!!
        }
        _Cut32 = ImageVector.Builder(
            name = "Cut32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.57f, 2.2f)
                curveToRelative(0.58f, -0.37f, 1.35f, -0.2f, 1.73f, 0.37f)
                lineToRelative(10.84f, 16.76f)
                arcTo(5.49f, 5.49f, 0f, true, true, 23f, 30f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -3.96f, -9.32f)
                lineTo(16f, 15.98f)
                lineToRelative(-3.04f, 4.7f)
                arcTo(5.48f, 5.48f, 0f, false, true, 9f, 30f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 1.86f, -10.67f)
                lineToRelative(3.65f, -5.65f)
                lineTo(8.2f, 3.93f)
                curveToRelative(-0.37f, -0.58f, -0.2f, -1.35f, 0.37f, -1.73f)
                close()
                moveTo(9f, 21.5f)
                arcToRelative(3f, 3f, 0f, true, false, 1.78f, 0.59f)
                lineToRelative(-0.15f, -0.11f)
                arcTo(2.98f, 2.98f, 0f, false, false, 9f, 21.5f)
                close()
                moveToRelative(14f, 0f)
                curveToRelative(-0.6f, 0f, -1.16f, 0.18f, -1.63f, 0.48f)
                lineToRelative(-0.15f, 0.1f)
                arcTo(3f, 3f, 0f, true, false, 23f, 21.5f)
                close()
                moveTo(21.7f, 2.57f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.1f, 1.36f)
                lineToRelative(-5.42f, 8.37f)
                lineTo(16.9f, 10f)
                lineToRelative(4.81f, -7.43f)
                close()
            }
        }.build()
        return _Cut32!!
    }

@Suppress("ObjectPropertyName")
private var _Cut32: ImageVector? = null
