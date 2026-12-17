package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Status48: ImageVector
    get() {
        if (_Status48 != null) {
            return _Status48!!
        }
        _Status48 = ImageVector.Builder(
            name = "Status48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32.05f, 6.05f)
                arcToRelative(7f, 7f, 0f, true, true, 9.9f, 9.9f)
                lineTo(29.6f, 28.3f)
                curveToRelative(-0.54f, 0.54f, -1.22f, 0.93f, -1.96f, 1.11f)
                lineToRelative(-10.08f, 2.55f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.52f, -1.52f)
                lineToRelative(2.55f, -10.08f)
                curveToRelative(0.18f, -0.74f, 0.57f, -1.42f, 1.11f, -1.96f)
                lineTo(32.05f, 6.05f)
                close()
                moveTo(24f, 8.5f)
                curveToRelative(0.87f, 0f, 1.73f, 0.07f, 2.56f, 0.21f)
                lineToRelative(2.1f, -2.1f)
                arcTo(18.02f, 18.02f, 0f, false, false, 6f, 24f)
                arcToRelative(18f, 18f, 0f, true, false, 35.39f, -4.66f)
                lineToRelative(-2.1f, 2.1f)
                arcTo(15.5f, 15.5f, 0f, true, true, 24f, 8.5f)
                close()
            }
        }.build()
        return _Status48!!
    }

@Suppress("ObjectPropertyName")
private var _Status48: ImageVector? = null
