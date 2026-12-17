package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditProhibited48: ImageVector
    get() {
        if (_EditProhibited48 != null) {
            return _EditProhibited48!!
        }
        _EditProhibited48 = ImageVector.Builder(
            name = "EditProhibited48",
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
                lineToRelative(-2.2f, 2.2f)
                lineTo(30f, 8.24f)
                lineToRelative(2.2f, -2.2f)
                close()
                moveTo(28.24f, 10f)
                lineTo(8.03f, 30.2f)
                arcToRelative(6f, 6f, 0f, false, false, -1.56f, 2.75f)
                lineToRelative(-2.43f, 9.49f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.52f, 1.52f)
                lineToRelative(9.49f, -2.42f)
                arcToRelative(6f, 6f, 0f, false, false, 2.76f, -1.58f)
                lineToRelative(2.44f, -2.44f)
                arcToRelative(13f, 13f, 0f, false, true, 15.28f, -15.28f)
                lineTo(38f, 19.77f)
                lineTo(28.23f, 10f)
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
        return _EditProhibited48!!
    }

@Suppress("ObjectPropertyName")
private var _EditProhibited48: ImageVector? = null
