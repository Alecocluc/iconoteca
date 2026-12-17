package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarCheckmark20: ImageVector
    get() {
        if (_StarCheckmark20 != null) {
            return _StarCheckmark20!!
        }
        _StarCheckmark20 = ImageVector.Builder(
            name = "StarCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.9f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                lineTo(7.17f, 6.8f)
                lineToRelative(-4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, false, -0.56f, 1.7f)
                lineToRelative(3.13f, 3.05f)
                lineToRelative(-0.74f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, 1.05f)
                lineToRelative(3.05f, -1.6f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.96f, -6.26f)
                lineToRelative(0.55f, -0.54f)
                arcToRelative(1f, 1f, 0f, false, false, -0.56f, -1.7f)
                lineToRelative(-4.31f, -0.63f)
                lineTo(10.9f, 2.9f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _StarCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _StarCheckmark20: ImageVector? = null
