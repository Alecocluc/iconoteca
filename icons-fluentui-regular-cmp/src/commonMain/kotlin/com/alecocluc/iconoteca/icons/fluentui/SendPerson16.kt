package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendPerson16: ImageVector
    get() {
        if (_SendPerson16 != null) {
            return _SendPerson16!!
        }
        _SendPerson16 = ImageVector.Builder(
            name = "SendPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.18f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.07f)
                lineTo(11.8f, 6.08f)
                curveToRelative(-0.42f, 0.1f, -0.8f, 0.3f, -1.14f, 0.56f)
                lineTo(2.32f, 2.47f)
                lineTo(3.87f, 7.5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.33f, 0.13f)
                curveToRelative(-0.14f, 0.27f, -0.24f, 0.56f, -0.29f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, 0f)
                horizontalLineTo(3.87f)
                lineToRelative(-1.55f, 5.03f)
                lineToRelative(7.31f, -3.65f)
                curveToRelative(0.1f, 0.32f, 0.25f, 0.62f, 0.45f, 0.89f)
                lineToRelative(-8.36f, 4.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.6f)
                lineTo(2.98f, 8f)
                lineTo(1.02f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.53f)
                close()
                moveTo(14.5f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(9f, 14.75f, 9f, 13.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _SendPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _SendPerson16: ImageVector? = null
