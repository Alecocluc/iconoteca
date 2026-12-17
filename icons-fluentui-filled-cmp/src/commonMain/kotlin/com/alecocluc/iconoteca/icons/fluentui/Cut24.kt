package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cut24: ImageVector
    get() {
        if (_Cut24 != null) {
            return _Cut24!!
        }
        _Cut24 = ImageVector.Builder(
            name = "Cut24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.83f, 2.44f)
                arcToRelative(1f, 1f, 0f, false, false, -1.66f, 1.12f)
                lineToRelative(4.8f, 7.11f)
                lineToRelative(-2.33f, 3.68f)
                arcTo(3.99f, 3.99f, 0f, false, false, 3f, 18f)
                arcToRelative(4f, 4f, 0f, true, false, 7.2f, -2.4f)
                lineToRelative(1.98f, -3.12f)
                lineToRelative(1.89f, 2.8f)
                arcTo(3.99f, 3.99f, 0f, false, false, 17f, 22f)
                arcToRelative(4f, 4f, 0f, true, false, -1.25f, -7.8f)
                lineToRelative(-3.62f, -5.38f)
                lineToRelative(-4.3f, -6.38f)
                close()
                moveTo(5f, 18f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(-0.48f, -9.21f)
                lineToRelative(3.33f, -5.26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.7f, -1.07f)
                lineTo(13.3f, 6.98f)
                lineToRelative(1.22f, 1.81f)
                close()
            }
        }.build()
        return _Cut24!!
    }

@Suppress("ObjectPropertyName")
private var _Cut24: ImageVector? = null
