package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageCircle24: ImageVector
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
                moveTo(12f, 3.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -6.51f, 13.96f)
                lineToRelative(4.93f, -4.84f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.16f, 0f)
                lineToRelative(4.93f, 4.84f)
                arcTo(8.5f, 8.5f, 0f, false, false, 12f, 3.5f)
                close()
                moveToRelative(5.45f, 15.02f)
                lineToRelative(-4.92f, -4.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.92f, 4.83f)
                arcToRelative(8.47f, 8.47f, 0f, false, false, 10.9f, 0f)
                close()
                moveTo(2f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, 20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                close()
                moveToRelative(13.25f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
            }
        }.build()
        return _ImageCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle24: ImageVector? = null
