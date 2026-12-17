package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Live20: ImageVector
    get() {
        if (_Live20 != null) {
            return _Live20!!
        }
        _Live20 = ImageVector.Builder(
            name = "Live20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.34f, 4.34f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5.4f, 5.4f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 9.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                close()
                moveToRelative(10.26f, 0f)
                curveToRelative(0.29f, -0.29f, 0.76f, -0.29f, 1.06f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, -9.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(6.46f, 6.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 4.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.07f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -7.08f)
                close()
                moveToRelative(6.01f, 0f)
                curveToRelative(0.3f, -0.29f, 0.77f, -0.29f, 1.06f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 7.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.07f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -4.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(10f, 8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _Live20!!
    }

@Suppress("ObjectPropertyName")
private var _Live20: ImageVector? = null
