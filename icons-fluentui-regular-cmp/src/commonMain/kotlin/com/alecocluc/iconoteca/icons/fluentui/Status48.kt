package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Status48: ImageVector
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
                moveTo(33.82f, 7.82f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 6.36f)
                lineTo(27.83f, 26.53f)
                curveToRelative(-0.22f, 0.22f, -0.5f, 0.38f, -0.8f, 0.46f)
                lineToRelative(-8.05f, 2.03f)
                lineTo(21f, 20.98f)
                curveToRelative(0.08f, -0.31f, 0.24f, -0.59f, 0.46f, -0.81f)
                lineTo(33.82f, 7.82f)
                close()
                moveToRelative(8.13f, -1.77f)
                arcToRelative(7f, 7f, 0f, false, false, -9.9f, 0f)
                lineTo(19.7f, 18.4f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -1.11f, 1.96f)
                lineToRelative(-2.55f, 10.08f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.52f, 1.52f)
                lineToRelative(10.08f, -2.55f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 1.96f, -1.11f)
                lineToRelative(12.35f, -12.35f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -9.9f)
                close()
                moveTo(26.56f, 8.71f)
                arcTo(15.5f, 15.5f, 0f, true, false, 39.3f, 21.44f)
                lineToRelative(2.1f, -2.1f)
                arcTo(18.02f, 18.02f, 0f, false, true, 24f, 42f)
                arcToRelative(18f, 18f, 0f, true, true, 4.66f, -35.39f)
                lineToRelative(-2.1f, 2.1f)
                close()
            }
        }.build()
        return _Status48!!
    }

@Suppress("ObjectPropertyName")
private var _Status48: ImageVector? = null
