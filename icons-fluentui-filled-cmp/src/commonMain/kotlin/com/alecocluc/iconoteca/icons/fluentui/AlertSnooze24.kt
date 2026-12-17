package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertSnooze24: ImageVector
    get() {
        if (_AlertSnooze24 != null) {
            return _AlertSnooze24!!
        }
        _AlertSnooze24 = ImageVector.Builder(
            name = "AlertSnooze24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.25f, 7f)
                horizontalLineToRelative(-2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(1.04f)
                lineToRelative(-1.65f, 2.31f)
                lineToRelative(-0.06f, 0.1f)
                curveToRelative(-0.25f, 0.48f, 0.1f, 1.09f, 0.67f, 1.09f)
                horizontalLineToRelative(2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineToRelative(-1.04f)
                lineToRelative(1.65f, -2.31f)
                lineToRelative(0.06f, -0.1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 15.25f, 7f)
                close()
                moveToRelative(6f, -5f)
                horizontalLineToRelative(-3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(2.13f)
                lineToRelative(-2.76f, 4.35f)
                lineToRelative(-0.05f, 0.09f)
                arcTo(0.75f, 0.75f, 0f, false, false, 17.75f, 9f)
                horizontalLineToRelative(3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineToRelative(-2.13f)
                lineToRelative(2.76f, -4.35f)
                lineToRelative(0.05f, -0.09f)
                arcTo(0.75f, 0.75f, 0f, false, false, 21.25f, 2f)
                close()
                moveTo(12.7f, 5.5f)
                horizontalLineToRelative(2.55f)
                curveToRelative(0.5f, 0f, 0.96f, 0.16f, 1.32f, 0.42f)
                lineToRelative(0.62f, -0.99f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.69f, -2.06f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -11f, 6.37f)
                verticalLineToRelative(4.26f)
                lineToRelative(-1.41f, 3.16f)
                arcTo(0.95f, 0.95f, 0f, false, false, 3.95f, 18f)
                horizontalLineToRelative(16.1f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0.87f, -1.34f)
                lineTo(19.5f, 13.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1.75f)
                lineToRelative(-0.39f, -0.03f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, -1.8f, 3f)
                lineToRelative(-0.06f, 0.02f)
                lineToRelative(-0.2f, 0.01f)
                horizontalLineToRelative(-2.55f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2f, -3.3f)
                lineToRelative(0.03f, -0.04f)
                lineToRelative(0.11f, -0.18f)
                lineToRelative(0.38f, -0.53f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, 1.18f, -3.93f)
                horizontalLineToRelative(0.05f)
                lineToRelative(0.2f, -0.02f)
                close()
                moveTo(14.96f, 19f)
                arcToRelative(3f, 3f, 0f, false, true, -5.92f, 0f)
                horizontalLineToRelative(5.92f)
                close()
            }
        }.build()
        return _AlertSnooze24!!
    }

@Suppress("ObjectPropertyName")
private var _AlertSnooze24: ImageVector? = null
