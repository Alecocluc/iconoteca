package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditOff12: ImageVector
    get() {
        if (_EditOff12 != null) {
            return _EditOff12!!
        }
        _EditOff12 = ImageVector.Builder(
            name = "EditOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(7f, 7.71f)
                lineToRelative(-2.64f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.26f, 0.14f)
                lineToRelative(-2.5f, 0.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 1f, 10.4f)
                lineToRelative(0.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, -0.25f)
                lineTo(4.29f, 5f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(9.5f, 5.2f)
                lineTo(8.42f, 6.29f)
                lineTo(5.7f, 3.6f)
                lineTo(6.79f, 2.5f)
                lineTo(9.5f, 5.2f)
                close()
                moveTo(7.74f, 1.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 2.7f, 2.7f)
                lineToRelative(-0.23f, 0.24f)
                lineToRelative(-2.7f, -2.7f)
                lineToRelative(0.23f, -0.24f)
                close()
            }
        }.build()
        return _EditOff12!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff12: ImageVector? = null
