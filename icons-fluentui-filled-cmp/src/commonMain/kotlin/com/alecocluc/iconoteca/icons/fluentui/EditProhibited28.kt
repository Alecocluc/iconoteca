package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditProhibited28: ImageVector
    get() {
        if (_EditProhibited28 != null) {
            return _EditProhibited28!!
        }
        _EditProhibited28 = ImageVector.Builder(
            name = "EditProhibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.29f, 3.15f)
                arcToRelative(3.93f, 3.93f, 0f, true, true, 5.56f, 5.56f)
                lineToRelative(-1.54f, 1.54f)
                lineToRelative(-5.56f, -5.56f)
                lineToRelative(1.54f, -1.54f)
                close()
                moveToRelative(-2.6f, 2.6f)
                lineTo(4.5f, 17.94f)
                curveToRelative(-0.44f, 0.44f, -0.76f, 0.98f, -0.93f, 1.58f)
                lineToRelative(-1.54f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.92f, 0.92f)
                lineToRelative(5.53f, -1.54f)
                curveToRelative(0.6f, -0.17f, 1.14f, -0.5f, 1.58f, -0.93f)
                lineToRelative(2f, -2f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 8.43f, -8.43f)
                lineToRelative(1.76f, -1.76f)
                lineToRelative(-5.56f, -5.56f)
                close()
                moveTo(19.5f, 27f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -2.97f, -0.97f)
                lineToRelative(7f, -7f)
                arcToRelative(5f, 5f, 0f, false, true, -4.03f, 7.97f)
                close()
                moveToRelative(2.97f, -9.03f)
                lineToRelative(-7f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 7f, -7f)
                close()
            }
        }.build()
        return _EditProhibited28!!
    }

@Suppress("ObjectPropertyName")
private var _EditProhibited28: ImageVector? = null
