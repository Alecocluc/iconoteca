package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextBaseline20: ImageVector
    get() {
        if (_TextBaseline20 != null) {
            return _TextBaseline20!!
        }
        _TextBaseline20 = ImageVector.Builder(
            name = "TextBaseline20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.46f, 3.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0f)
                lineToRelative(-4f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.4f)
                lineTo(8.02f, 10f)
                horizontalLineToRelative(3.96f)
                lineToRelative(1.56f, 3.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, -0.4f)
                lineToRelative(-4f, -9.5f)
                close()
                moveToRelative(1.1f, 5.2f)
                horizontalLineTo(8.44f)
                lineTo(10f, 5.29f)
                lineTo(11.56f, 9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
            }
        }.build()
        return _TextBaseline20!!
    }

@Suppress("ObjectPropertyName")
private var _TextBaseline20: ImageVector? = null
