package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineDashes24: ImageVector
    get() {
        if (_LineDashes24 != null) {
            return _LineDashes24!!
        }
        _LineDashes24 = ImageVector.Builder(
            name = "LineDashes24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.7f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.41f)
                lineToRelative(-0.5f, 0.5f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.41f)
                lineToRelative(0.5f, -0.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
                moveToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.41f)
                lineToRelative(-1f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineToRelative(0.99f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 0f)
                close()
                moveToRelative(-4.5f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(1f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                close()
                moveTo(8.7f, 16.7f)
                arcTo(1f, 1f, 0f, true, false, 7.3f, 15.3f)
                lineToRelative(-1f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(1f, -0.99f)
                close()
                moveToRelative(-4.49f, 4.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, -1.42f)
                lineToRelative(-0.5f, 0.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.41f, 1.42f)
                lineToRelative(0.5f, -0.5f)
                close()
            }
        }.build()
        return _LineDashes24!!
    }

@Suppress("ObjectPropertyName")
private var _LineDashes24: ImageVector? = null
