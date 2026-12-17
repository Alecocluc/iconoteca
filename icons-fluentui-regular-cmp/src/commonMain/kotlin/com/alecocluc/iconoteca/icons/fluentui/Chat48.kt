package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Chat48: ImageVector
    get() {
        if (_Chat48 != null) {
            return _Chat48!!
        }
        _Chat48 = ImageVector.Builder(
            name = "Chat48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6.5f)
                arcTo(17.5f, 17.5f, 0f, false, false, 8.84f, 32.74f)
                curveToRelative(0.17f, 0.3f, 0.21f, 0.65f, 0.12f, 0.97f)
                lineToRelative(-2.12f, 7.44f)
                lineToRelative(7.44f, -2.11f)
                curveToRelative(0.33f, -0.1f, 0.68f, -0.05f, 0.97f, 0.12f)
                arcTo(17.5f, 17.5f, 0f, true, false, 24f, 6.5f)
                close()
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 10.47f, 17.59f)
                lineToRelative(-8.24f, 2.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.16f, -2.16f)
                lineToRelative(2.34f, -8.24f)
                arcTo(19.92f, 19.92f, 0f, false, true, 4f, 24f)
                close()
                moveToRelative(12f, -3.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-13.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(1.25f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _Chat48!!
    }

@Suppress("ObjectPropertyName")
private var _Chat48: ImageVector? = null
