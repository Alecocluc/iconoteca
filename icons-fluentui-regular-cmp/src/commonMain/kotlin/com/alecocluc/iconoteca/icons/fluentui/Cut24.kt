package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cut24: ImageVector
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
                moveTo(12.14f, 9.34f)
                lineTo(7.37f, 2.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.24f, 0.84f)
                lineToRelative(5.13f, 7.55f)
                lineToRelative(-2.4f, 3.74f)
                arcToRelative(4f, 4f, 0f, true, false, 1.18f, 0.94f)
                lineToRelative(2.14f, -3.33f)
                lineToRelative(2.06f, 3.03f)
                arcTo(3.99f, 3.99f, 0f, false, false, 17f, 22f)
                arcToRelative(4f, 4f, 0f, true, false, -1.5f, -7.71f)
                lineToRelative(-2.44f, -3.6f)
                lineToRelative(-0.92f, -1.35f)
                close()
                moveTo(4.5f, 18f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(-0.56f, -8.68f)
                lineToRelative(3.94f, -6.17f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.26f, -0.8f)
                lineToRelative(-3.6f, 5.62f)
                lineToRelative(0.92f, 1.35f)
                close()
            }
        }.build()
        return _Cut24!!
    }

@Suppress("ObjectPropertyName")
private var _Cut24: ImageVector? = null
