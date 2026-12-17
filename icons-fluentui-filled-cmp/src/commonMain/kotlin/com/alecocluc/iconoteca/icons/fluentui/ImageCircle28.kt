package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageCircle28: ImageVector
    get() {
        if (_ImageCircle28 != null) {
            return _ImageCircle28!!
        }
        _ImageCircle28 = ImageVector.Builder(
            name = "ImageCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, false, false, -8.98f, 19.96f)
                lineToRelative(7.58f, -7.4f)
                arcToRelative(2f, 2f, 0f, false, true, 2.8f, 0f)
                lineToRelative(7.58f, 7.4f)
                arcTo(12f, 12f, 0f, false, false, 14f, 2f)
                close()
                moveToRelative(7.92f, 21.01f)
                lineToRelative(-7.57f, -7.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-7.57f, 7.38f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 15.84f, 0f)
                close()
                moveTo(20.5f, 9.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
            }
        }.build()
        return _ImageCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle28: ImageVector? = null
