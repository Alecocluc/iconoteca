package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Heart48: ImageVector
    get() {
        if (_Heart48 != null) {
            return _Heart48!!
        }
        _Heart48 = ImageVector.Builder(
            name = "Heart48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.92f, 10.15f)
                curveToRelative(4.12f, -3.3f, 10.04f, -3f, 13.8f, 0.69f)
                lineTo(24f, 13.06f)
                lineToRelative(2.27f, -2.22f)
                arcTo(10.42f, 10.42f, 0f, false, true, 40.9f, 25.67f)
                lineTo(24.88f, 41.64f)
                curveToRelative(-0.48f, 0.48f, -1.27f, 0.48f, -1.76f, 0f)
                lineTo(7.09f, 25.67f)
                arcToRelative(10.42f, 10.42f, 0f, false, true, 0.83f, -15.52f)
                close()
                moveToRelative(12.06f, 2.48f)
                arcTo(7.92f, 7.92f, 0f, false, false, 8.85f, 23.9f)
                lineTo(24f, 38.99f)
                lineToRelative(15.15f, -15.1f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, -11.13f, -11.26f)
                lineToRelative(-3.14f, 3.07f)
                curveToRelative(-0.49f, 0.48f, -1.27f, 0.48f, -1.75f, 0f)
                lineToRelative(-3.15f, -3.07f)
                close()
            }
        }.build()
        return _Heart48!!
    }

@Suppress("ObjectPropertyName")
private var _Heart48: ImageVector? = null
