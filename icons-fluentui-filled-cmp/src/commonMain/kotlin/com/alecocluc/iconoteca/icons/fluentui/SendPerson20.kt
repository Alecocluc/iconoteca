package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendPerson20: ImageVector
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
                moveTo(2.72f, 2.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.58f)
                lineToRelative(1.5f, 5.62f)
                curveToRelative(0.05f, 0.19f, 0.2f, 0.33f, 0.4f, 0.36f)
                lineToRelative(6.85f, 1.14f)
                curveToRelative(0.28f, 0.05f, 0.28f, 0.45f, 0f, 0.5f)
                lineToRelative(-6.85f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.36f)
                lineToRelative(-1.5f, 5.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.58f)
                lineToRelative(9.78f, -4.9f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, 4.85f, -2.36f)
                lineToRelative(0.37f, -0.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.89f)
                lineToRelative(-15f, -7.5f)
                close()
                moveTo(17.5f, 13f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 18.75f, 12f, 17.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _SendPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _SendPerson20: ImageVector? = null
