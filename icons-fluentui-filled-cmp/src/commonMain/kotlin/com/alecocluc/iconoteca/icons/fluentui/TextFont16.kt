package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFont16: ImageVector
    get() {
        if (_TextFont16 != null) {
            return _TextFont16!!
        }
        _TextFont16 = ImageVector.Builder(
            name = "TextFont16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.88f, 2.02f)
                curveToRelative(0.3f, 0f, 0.59f, 0.19f, 0.7f, 0.48f)
                lineToRelative(1.56f, 4.04f)
                lineToRelative(-0.8f, 2.07f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, -0.04f, -0.07f)
                lineTo(6f, 7.75f)
                horizontalLineTo(3.76f)
                lineToRelative(-0.3f, 0.79f)
                arcTo(0.75f, 0.75f, 0f, true, true, 2.05f, 8f)
                lineToRelative(2.12f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.7f, -0.48f)
                close()
                moveToRelative(-0.54f, 4.23f)
                horizontalLineToRelative(1.08f)
                lineToRelative(-0.54f, -1.4f)
                lineToRelative(-0.54f, 1.4f)
                close()
                moveToRelative(5.86f, -1.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineTo(5.73f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.02f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.09f, -1.5f)
                lineToRelative(0.38f, -1f)
                horizontalLineToRelative(3.56f)
                lineToRelative(0.38f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                lineToRelative(-0.74f, -1.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.05f, -0.12f)
                lineTo(10.2f, 4.5f)
                close()
                moveToRelative(0.5f, 5.51f)
                horizontalLineTo(8.3f)
                lineToRelative(1.2f, -3.15f)
                lineTo(10.7f, 10f)
                close()
            }
        }.build()
        return _TextFont16!!
    }

@Suppress("ObjectPropertyName")
private var _TextFont16: ImageVector? = null
