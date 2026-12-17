package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkStarburst48: ImageVector
    get() {
        if (_CheckmarkStarburst48 != null) {
            return _CheckmarkStarburst48!!
        }
        _CheckmarkStarburst48 = ImageVector.Builder(
            name = "CheckmarkStarburst48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.1f, 7.28f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 6.95f, -2.85f)
                lineTo(23f, 5.71f)
                curveToRelative(0.69f, 0.3f, 1.47f, 0.3f, 2.16f, 0.01f)
                lineToRelative(2.96f, -1.25f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 6.92f, 2.9f)
                lineToRelative(1.18f, 2.99f)
                curveToRelative(0.28f, 0.7f, 0.83f, 1.25f, 1.53f, 1.53f)
                lineToRelative(2.97f, 1.21f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 2.85f, 6.95f)
                lineTo(42.29f, 23f)
                curveToRelative(-0.3f, 0.69f, -0.3f, 1.47f, -0.01f, 2.16f)
                lineToRelative(1.25f, 2.96f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -2.9f, 6.92f)
                lineToRelative(-2.99f, 1.18f)
                curveToRelative(-0.7f, 0.28f, -1.25f, 0.83f, -1.53f, 1.53f)
                lineToRelative(-1.21f, 2.97f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -6.95f, 2.85f)
                lineTo(25f, 42.29f)
                curveToRelative(-0.69f, -0.3f, -1.47f, -0.3f, -2.16f, -0.01f)
                lineToRelative(-2.96f, 1.25f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -6.92f, -2.9f)
                lineToRelative(-1.18f, -2.99f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -1.53f, -1.53f)
                lineTo(7.28f, 34.9f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -2.85f, -6.95f)
                lineTo(5.71f, 25f)
                curveToRelative(0.3f, -0.69f, 0.3f, -1.47f, 0.01f, -2.16f)
                lineToRelative(-1.25f, -2.96f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 2.9f, -6.92f)
                lineToRelative(2.99f, -1.18f)
                curveToRelative(0.7f, -0.28f, 1.25f, -0.83f, 1.53f, -1.53f)
                lineToRelative(1.21f, -2.97f)
                close()
                moveToRelative(19.53f, 10.34f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineTo(20.75f, 27.73f)
                lineToRelative(-3.62f, -3.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(11f, -11f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                close()
            }
        }.build()
        return _CheckmarkStarburst48!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkStarburst48: ImageVector? = null
