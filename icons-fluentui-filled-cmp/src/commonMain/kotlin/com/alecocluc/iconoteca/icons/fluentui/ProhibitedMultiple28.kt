package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ProhibitedMultiple28: ImageVector
    get() {
        if (_ProhibitedMultiple28 != null) {
            return _ProhibitedMultiple28!!
        }
        _ProhibitedMultiple28 = ImageVector.Builder(
            name = "ProhibitedMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.64f, 6.64f)
                arcToRelative(9f, 9f, 0f, false, true, 11.98f, -0.67f)
                lineTo(5.97f, 18.62f)
                arcToRelative(9f, 9f, 0f, false, true, 0.67f, -11.98f)
                close()
                moveToRelative(0.74f, 13.4f)
                lineTo(20.03f, 7.37f)
                arcTo(9f, 9f, 0f, false, true, 7.38f, 20.03f)
                close()
                moveToRelative(13.4f, -14.82f)
                arcTo(11f, 11f, 0f, true, false, 5.22f, 20.78f)
                arcTo(11f, 11f, 0f, false, false, 20.78f, 5.22f)
                close()
                moveTo(25f, 13f)
                arcTo(12f, 12f, 0f, false, true, 9.33f, 24.43f)
                arcToRelative(11f, 11f, 0f, false, false, 15.1f, -15.1f)
                arcTo(12f, 12f, 0f, false, true, 25f, 13f)
                close()
            }
        }.build()
        return _ProhibitedMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedMultiple28: ImageVector? = null
