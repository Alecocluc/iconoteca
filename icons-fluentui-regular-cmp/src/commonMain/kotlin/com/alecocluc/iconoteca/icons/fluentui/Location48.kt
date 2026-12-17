package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Location48: ImageVector
    get() {
        if (_Location48 != null) {
            return _Location48!!
        }
        _Location48 = ImageVector.Builder(
            name = "Location48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(17f, 17f, 0f, false, true, 13f, 27.96f)
                lineToRelative(-0.02f, 0.02f)
                lineToRelative(-0.02f, 0.02f)
                horizontalLineTo(37f)
                lineTo(26.91f, 42.7f)
                arcToRelative(4f, 4f, 0f, false, true, -5.82f, 0f)
                lineTo(11f, 32f)
                horizontalLineToRelative(0.04f)
                lineToRelative(-0.02f, -0.02f)
                lineToRelative(-0.02f, -0.02f)
                arcTo(17.05f, 17.05f, 0f, false, true, 7f, 21f)
                arcTo(17f, 17f, 0f, false, true, 24f, 4f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(14.5f, 14.5f, 0f, false, false, -11.06f, 23.88f)
                lineToRelative(0.31f, 0.36f)
                lineTo(22.91f, 41f)
                curveToRelative(0.59f, 0.62f, 1.59f, 0.62f, 2.18f, 0f)
                lineToRelative(9.66f, -10.26f)
                lineToRelative(0.3f, -0.36f)
                arcTo(14.5f, 14.5f, 0f, false, false, 24f, 6.5f)
                close()
                moveToRelative(0f, 7.5f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
            }
        }.build()
        return _Location48!!
    }

@Suppress("ObjectPropertyName")
private var _Location48: ImageVector? = null
