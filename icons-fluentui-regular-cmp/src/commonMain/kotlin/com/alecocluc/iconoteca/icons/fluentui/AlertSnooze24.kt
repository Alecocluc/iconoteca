package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertSnooze24: ImageVector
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
                moveTo(12f, 3.5f)
                curveToRelative(-3.1f, 0f, -6f, 2.43f, -6f, 6.25f)
                verticalLineToRelative(4.15f)
                lineTo(4.68f, 17f)
                horizontalLineToRelative(14.67f)
                lineTo(18f, 13.9f)
                verticalLineToRelative(-2.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.84f)
                lineToRelative(1.38f, 3.16f)
                curveToRelative(0.36f, 0.82f, -0.24f, 1.75f, -1.15f, 1.75f)
                horizontalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                horizontalLineTo(4.3f)
                curveToRelative(-0.9f, 0f, -1.5f, -0.91f, -1.15f, -1.74f)
                lineTo(4.5f, 13.6f)
                verticalLineTo(9.75f)
                arcToRelative(7.53f, 7.53f, 0f, false, true, 10f, -7.32f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.5f, 1.42f)
                arcToRelative(5.96f, 5.96f, 0f, false, false, -2f, -0.35f)
                close()
                moveTo(12f, 20f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(3.25f, -13f)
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
            }
        }.build()
        return _AlertSnooze24!!
    }

@Suppress("ObjectPropertyName")
private var _AlertSnooze24: ImageVector? = null
