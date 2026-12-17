package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendPerson24: ImageVector
    get() {
        if (_SendPerson24 != null) {
            return _SendPerson24!!
        }
        _SendPerson24 = ImageVector.Builder(
            name = "SendPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.81f, 11.95f)
                lineToRelative(-7.53f, 1.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.38f, 0.31f)
                lineToRelative(-2.6f, 6.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.03f, 0.94f)
                lineToRelative(10.72f, -5.35f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.98f, -2.99f)
                lineToRelative(1.3f, -0.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.34f)
                lineToRelative(-18f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.03f, 0.94f)
                lineToRelative(2.6f, 6.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.38f, 0.32f)
                lineToRelative(7.53f, 1.26f)
                arcToRelative(0.2f, 0.2f, 0f, false, true, 0f, 0.39f)
                close()
                moveTo(20f, 15.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(13f, 22.44f, 13f, 20.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _SendPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _SendPerson24: ImageVector? = null
