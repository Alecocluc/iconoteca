package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cut20: ImageVector
    get() {
        if (_Cut20 != null) {
            return _Cut20!!
        }
        _Cut20 = ImageVector.Builder(
            name = "Cut20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.92f, 2.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.84f, 0.54f)
                lineTo(9.4f, 9.43f)
                lineToRelative(-1.92f, 2.96f)
                arcToRelative(3f, 3f, 0f, true, false, 0.78f, 0.64f)
                lineTo(10f, 10.35f)
                lineToRelative(1.74f, 2.68f)
                arcToRelative(3f, 3f, 0f, true, false, 0.78f, -0.64f)
                lineTo(5.92f, 2.23f)
                close()
                moveTo(14f, 17f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveTo(4f, 15f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(7.2f, -6.49f)
                lineToRelative(-0.6f, -0.92f)
                lineToRelative(3.48f, -5.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, 0.54f)
                lineToRelative(-3.73f, 5.74f)
                close()
            }
        }.build()
        return _Cut20!!
    }

@Suppress("ObjectPropertyName")
private var _Cut20: ImageVector? = null
