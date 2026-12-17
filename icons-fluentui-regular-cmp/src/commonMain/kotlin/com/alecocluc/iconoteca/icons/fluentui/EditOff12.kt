package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditOff12: ImageVector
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
                moveToRelative(1.31f, 7.1f)
                lineToRelative(-0.32f, 1.61f)
                lineToRelative(1.62f, -0.32f)
                lineTo(6.29f, 7f)
                lineTo(5f, 5.7f)
                lineTo(2.46f, 8.26f)
                close()
                moveToRelative(5.28f, -6.69f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 2.7f, 2.7f)
                lineTo(8.42f, 6.3f)
                lineToRelative(-0.71f, -0.7f)
                lineTo(8.79f, 4.5f)
                lineTo(7.5f, 3.2f)
                lineTo(6.42f, 4.3f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(1.4f, -1.4f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, 0.08f, -0.08f)
                lineToRelative(0.55f, -0.55f)
                close()
                moveToRelative(2f, 0.7f)
                arcToRelative(0.91f, 0.91f, 0f, false, false, -1.3f, 0f)
                lineToRelative(-0.23f, 0.24f)
                lineToRelative(1.3f, 1.3f)
                lineToRelative(0.23f, -0.24f)
                arcToRelative(0.91f, 0.91f, 0f, false, false, 0f, -1.3f)
                close()
            }
        }.build()
        return _EditOff12!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff12: ImageVector? = null
