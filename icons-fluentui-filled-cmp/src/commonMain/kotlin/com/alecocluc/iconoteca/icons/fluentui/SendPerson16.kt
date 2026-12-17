package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendPerson16: ImageVector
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
                moveTo(1.72f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, 0.55f)
                lineToRelative(1.4f, 4.85f)
                curveToRelative(0.06f, 0.18f, 0.21f, 0.32f, 0.4f, 0.35f)
                lineToRelative(5.69f, 0.95f)
                curveToRelative(0.27f, 0.06f, 0.27f, 0.44f, 0f, 0.5f)
                lineToRelative(-5.69f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.35f)
                lineToRelative(-1.4f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.55f)
                lineToRelative(8.36f, -4.18f)
                arcToRelative(3f, 3f, 0f, false, true, 1.71f, -4.69f)
                lineTo(1.72f, 1.05f)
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
