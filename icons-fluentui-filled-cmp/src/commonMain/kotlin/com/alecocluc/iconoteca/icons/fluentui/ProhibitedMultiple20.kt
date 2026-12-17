package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProhibitedMultiple20: ImageVector
    get() {
        if (_ProhibitedMultiple20 != null) {
            return _ProhibitedMultiple20!!
        }
        _ProhibitedMultiple20 = ImageVector.Builder(
            name = "ProhibitedMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.11f, 5.11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.21f, -0.5f)
                lineToRelative(-7.7f, 7.71f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0.5f, -7.2f)
                close()
                moveToRelative(0.57f, 8.27f)
                lineToRelative(7.7f, -7.7f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -7.7f, 7.7f)
                close()
                moveToRelative(8.27f, -9.33f)
                arcToRelative(7f, 7f, 0f, true, false, -9.9f, 9.9f)
                arcToRelative(7f, 7f, 0f, false, false, 9.9f, -9.9f)
                close()
                moveTo(17f, 9f)
                arcToRelative(8f, 8f, 0f, false, true, -9.77f, 7.8f)
                arcToRelative(7f, 7f, 0f, false, false, 9.57f, -9.57f)
                curveToRelative(0.13f, 0.57f, 0.2f, 1.16f, 0.2f, 1.77f)
                close()
            }
        }.build()
        return _ProhibitedMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedMultiple20: ImageVector? = null
