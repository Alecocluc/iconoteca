package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guitar28: ImageVector
    get() {
        if (_Guitar28 != null) {
            return _Guitar28!!
        }
        _Guitar28 = ImageVector.Builder(
            name = "Guitar28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.2f, 4.13f)
                lineToRelative(1.5f, -1.52f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 0f)
                lineTo(25.3f, 3.8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-1.5f, 1.53f)
                lineToRelative(-2.6f, -2.6f)
                close()
                moveTo(20.13f, 5.2f)
                lineToRelative(-4.2f, 4.25f)
                lineToRelative(-0.19f, -0.2f)
                arcToRelative(3.2f, 3.2f, 0f, false, false, -5.13f, 0.84f)
                lineToRelative(-0.5f, 1.02f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, -1f, 0.49f)
                lineToRelative(-0.1f, -0.02f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, -5.58f, 2.13f)
                arcToRelative(7.22f, 7.22f, 0f, false, false, 0.68f, 9.44f)
                lineToRelative(0.73f, 0.73f)
                arcToRelative(7.22f, 7.22f, 0f, false, false, 9.44f, 0.67f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, 2.13f, -5.58f)
                lineToRelative(-0.02f, -0.09f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, 0.5f, -1f)
                lineToRelative(1.01f, -0.5f)
                arcToRelative(3.2f, 3.2f, 0f, false, false, 0.84f, -5.13f)
                lineToRelative(-0.2f, -0.2f)
                lineToRelative(4.19f, -4.25f)
                lineToRelative(-2.6f, -2.6f)
                close()
                moveTo(10.59f, 17.4f)
                arcToRelative(2f, 2f, 0f, true, true, 2.82f, -2.82f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 2.82f)
                close()
            }
        }.build()
        return _Guitar28!!
    }

@Suppress("ObjectPropertyName")
private var _Guitar28: ImageVector? = null
