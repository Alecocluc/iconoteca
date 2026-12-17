package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Heart28: ImageVector
    get() {
        if (_Heart28 != null) {
            return _Heart28!!
        }
        _Heart28 = ImageVector.Builder(
            name = "Heart28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.6f, 6.2f)
                arcToRelative(6.52f, 6.52f, 0f, true, true, 9.51f, 8.9f)
                lineToRelative(-9.58f, 9.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0f)
                lineTo(3.89f, 15.1f)
                arcToRelative(6.52f, 6.52f, 0f, true, true, 9.5f, -8.92f)
                lineToRelative(0.61f, 0.68f)
                lineToRelative(0.6f, -0.68f)
                close()
                moveToRelative(8.65f, 1f)
                arcToRelative(5.02f, 5.02f, 0f, false, false, -7.52f, -0.01f)
                lineTo(14.56f, 8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.12f, 0f)
                lineTo(12.27f, 7.2f)
                arcToRelative(5.02f, 5.02f, 0f, true, false, -7.32f, 6.86f)
                lineTo(14f, 23.18f)
                lineToRelative(9.05f, -9.13f)
                arcToRelative(5.02f, 5.02f, 0f, false, false, 0.2f, -6.85f)
                close()
            }
        }.build()
        return _Heart28!!
    }

@Suppress("ObjectPropertyName")
private var _Heart28: ImageVector? = null
