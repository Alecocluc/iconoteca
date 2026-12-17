package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Live24: ImageVector
    get() {
        if (_Live24 != null) {
            return _Live24!!
        }
        _Live24 = ImageVector.Builder(
            name = "Live24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.99f, 4.93f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, 12.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -14.14f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveToRelative(13.08f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, 14.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -12.02f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                close()
                moveTo(8.82f, 7.76f)
                curveToRelative(0.3f, 0.29f, 0.3f, 0.76f, 0f, 1.06f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 6.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                curveToRelative(0.29f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveToRelative(7.42f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -6.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                close()
                moveTo(12f, 10.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _Live24!!
    }

@Suppress("ObjectPropertyName")
private var _Live24: ImageVector? = null
