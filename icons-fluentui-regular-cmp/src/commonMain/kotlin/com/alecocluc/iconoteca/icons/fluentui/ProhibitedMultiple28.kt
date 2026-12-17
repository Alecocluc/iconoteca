package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProhibitedMultiple28: ImageVector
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
                moveTo(6.28f, 6.28f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 12.89f, -0.5f)
                lineTo(5.77f, 19.16f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 0.51f, -12.89f)
                close()
                moveToRelative(0.55f, 13.95f)
                lineToRelative(13.4f, -13.4f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, -13.4f, 13.4f)
                close()
                moveToRelative(13.95f, -15f)
                arcTo(11f, 11f, 0f, true, false, 5.22f, 20.77f)
                arcTo(11f, 11f, 0f, false, false, 20.78f, 5.22f)
                close()
                moveTo(25f, 13f)
                arcTo(12f, 12f, 0f, false, true, 9.77f, 24.56f)
                arcToRelative(11f, 11f, 0f, false, false, 14.8f, -14.8f)
                curveToRelative(0.28f, 1.04f, 0.43f, 2.12f, 0.43f, 3.24f)
                close()
            }
        }.build()
        return _ProhibitedMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedMultiple28: ImageVector? = null
