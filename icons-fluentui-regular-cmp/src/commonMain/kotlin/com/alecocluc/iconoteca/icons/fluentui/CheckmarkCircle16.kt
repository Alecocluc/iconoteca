package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkCircle16: ImageVector
    get() {
        if (_CheckmarkCircle16 != null) {
            return _CheckmarkCircle16!!
        }
        _CheckmarkCircle16 = ImageVector.Builder(
            name = "CheckmarkCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(6f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveToRelative(2.85f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.9f, 2.9f)
                lineToRelative(-1.4f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(6.9f, 10.1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3.25f, -3.25f)
                close()
            }
        }.build()
        return _CheckmarkCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircle16: ImageVector? = null
