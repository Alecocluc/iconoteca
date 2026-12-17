package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendPerson20: ImageVector
    get() {
        if (_SendPerson20 != null) {
            return _SendPerson20!!
        }
        _SendPerson20 = ImageVector.Builder(
            name = "SendPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.18f, 2.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.06f)
                lineToRelative(15f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, 0.9f)
                lineToRelative(-14.01f, -7f)
                lineTo(4.88f, 9.5f)
                horizontalLineToRelative(6.62f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(4.88f)
                lineToRelative(-1.61f, 6.06f)
                lineToRelative(9.47f, -4.74f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -0.24f, 1.24f)
                lineToRelative(-9.78f, 4.89f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.58f)
                lineTo(3.98f, 10f)
                lineTo(2.02f, 2.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.52f)
                close()
                moveTo(15.5f, 15f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(2.5f, 0f, 3.5f, -1.25f, 3.5f, -2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                curveToRelative(0f, 1.25f, 1f, 2.5f, 3.5f, 2.5f)
                close()
            }
        }.build()
        return _SendPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _SendPerson20: ImageVector? = null
