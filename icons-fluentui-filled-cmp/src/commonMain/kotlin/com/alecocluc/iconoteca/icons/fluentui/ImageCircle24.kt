package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageCircle24: ImageVector
    get() {
        if (_ImageCircle24 != null) {
            return _ImageCircle24!!
        }
        _ImageCircle24 = ImageVector.Builder(
            name = "ImageCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.56f, 18.54f)
                arcToRelative(10f, 10f, 0f, true, false, -15.13f, 0f)
                lineToRelative(5.99f, -5.9f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.16f, 0f)
                lineToRelative(5.98f, 5.9f)
                close()
                moveTo(18.5f, 19.6f)
                lineToRelative(-5.97f, -5.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(5.5f, 19.6f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, 13f, 0f)
                close()
                moveToRelative(-1f, -11.1f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _ImageCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle24: ImageVector? = null
