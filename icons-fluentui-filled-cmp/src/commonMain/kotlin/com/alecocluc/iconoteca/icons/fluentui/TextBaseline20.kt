package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBaseline20: ImageVector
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
                moveTo(10.7f, 3.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3.75f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, 0.56f)
                lineToRelative(1.2f, -3.03f)
                horizontalLineToRelative(3.7f)
                lineToRelative(1.2f, 3.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, -0.56f)
                lineToRelative(-3.75f, -9.5f)
                close()
                moveTo(11.27f, 9f)
                horizontalLineTo(8.73f)
                lineTo(10f, 5.8f)
                lineTo(11.27f, 9f)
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
