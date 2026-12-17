package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenProhibited48: ImageVector
    get() {
        if (_PenProhibited48 != null) {
            return _PenProhibited48!!
        }
        _PenProhibited48 = ImageVector.Builder(
            name = "PenProhibited48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32.2f, 6.03f)
                arcToRelative(6.9f, 6.9f, 0f, true, true, 9.77f, 9.76f)
                lineToRelative(-6.45f, 6.45f)
                arcToRelative(13.07f, 13.07f, 0f, false, false, -3.31f, -0.22f)
                lineToRelative(8f, -8f)
                arcToRelative(4.4f, 4.4f, 0f, true, false, -6.24f, -6.23f)
                lineTo(9.81f, 31.96f)
                curveToRelative(-0.45f, 0.45f, -0.77f, 1f, -0.92f, 1.61f)
                lineToRelative(-1.9f, 7.45f)
                lineToRelative(7.44f, -1.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 1.6f, -0.92f)
                lineToRelative(4f, -3.99f)
                arcToRelative(13.15f, 13.15f, 0f, false, false, 0.21f, 3.31f)
                lineToRelative(-2.43f, 2.44f)
                arcToRelative(6f, 6f, 0f, false, true, -2.76f, 1.58f)
                lineToRelative(-9.49f, 2.42f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.52f, -1.52f)
                lineToRelative(2.43f, -9.49f)
                arcToRelative(6f, 6f, 0f, false, true, 1.57f, -2.75f)
                lineTo(32.2f, 6.03f)
                close()
                moveTo(33f, 46f)
                arcToRelative(11f, 11f, 0f, true, false, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, false, 0f, 22f)
                close()
                moveToRelative(0f, -2.5f)
                curveToRelative(-1.9f, 0f, -3.65f, -0.62f, -5.06f, -1.67f)
                lineToRelative(11.89f, -11.9f)
                arcTo(8.5f, 8.5f, 0f, false, true, 33f, 43.5f)
                close()
                moveToRelative(5.06f, -15.33f)
                lineToRelative(-11.89f, 11.9f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 11.9f, -11.9f)
                close()
            }
        }.build()
        return _PenProhibited48!!
    }

@Suppress("ObjectPropertyName")
private var _PenProhibited48: ImageVector? = null
