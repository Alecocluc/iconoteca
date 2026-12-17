package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Live16: ImageVector
    get() {
        if (_Live16 != null) {
            return _Live16!!
        }
        _Live16 = ImageVector.Builder(
            name = "Live16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.05f, 3.05f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4.1f, 4.11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 7.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -9.9f)
                close()
                moveToRelative(8.84f, 0f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 9.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -7.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(5.17f, 5.17f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 3.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                close()
                moveToRelative(4.6f, 0f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -3.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(8f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _Live16!!
    }

@Suppress("ObjectPropertyName")
private var _Live16: ImageVector? = null
