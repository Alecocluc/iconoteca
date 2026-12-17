package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditOff48: ImageVector
    get() {
        if (_EditOff48 != null) {
            return _EditOff48!!
        }
        _EditOff48 = ImageVector.Builder(
            name = "EditOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(28f, 29.77f)
                lineToRelative(13.87f, 13.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineTo(18.23f, 20f)
                lineTo(8.03f, 30.2f)
                arcToRelative(6f, 6f, 0f, false, false, -1.56f, 2.76f)
                lineToRelative(-2.43f, 9.48f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.52f, 1.52f)
                lineToRelative(9.49f, -2.42f)
                arcToRelative(6f, 6f, 0f, false, false, 2.76f, -1.58f)
                lineTo(28f, 29.76f)
                close()
                moveToRelative(10f, -10f)
                lineToRelative(-6.46f, 6.46f)
                lineToRelative(-9.77f, -9.76f)
                lineTo(28.23f, 10f)
                lineTo(38f, 19.77f)
                close()
                moveTo(32.2f, 6.03f)
                arcToRelative(6.9f, 6.9f, 0f, true, true, 9.77f, 9.76f)
                lineToRelative(-2.2f, 2.2f)
                lineTo(30f, 8.24f)
                lineToRelative(2.2f, -2.2f)
                close()
            }
        }.build()
        return _EditOff48!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff48: ImageVector? = null
