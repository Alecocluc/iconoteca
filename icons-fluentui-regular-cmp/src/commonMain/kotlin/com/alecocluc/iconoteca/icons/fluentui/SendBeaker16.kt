package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendBeaker16: ImageVector
    get() {
        if (_SendBeaker16 != null) {
            return _SendBeaker16!!
        }
        _SendBeaker16 = ImageVector.Builder(
            name = "SendBeaker16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.18f, 0.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.07f)
                lineTo(12.62f, 6f)
                horizontalLineToRelative(-2.23f)
                lineTo(2.32f, 1.97f)
                lineTo(3.87f, 7f)
                horizontalLineToRelative(5.21f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(3.87f)
                lineToRelative(-1.55f, 5.03f)
                lineTo(10f, 9.19f)
                verticalLineToRelative(1.12f)
                lineToRelative(-8.28f, 4.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.6f)
                lineTo(2.98f, 7.5f)
                lineTo(1.02f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.53f)
                close()
                moveTo(14f, 10.4f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, 0.92f)
                lineToRelative(0.35f, 0.68f)
                horizontalLineToRelative(-4.14f)
                lineToRelative(0.35f, -0.67f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, -0.92f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(2.4f)
                close()
                moveTo(9.9f, 13f)
                lineToRelative(-0.8f, 1.54f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, 1.46f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 0.89f, -1.46f)
                lineToRelative(-0.8f, -1.54f)
                horizontalLineTo(9.9f)
                close()
            }
        }.build()
        return _SendBeaker16!!
    }

@Suppress("ObjectPropertyName")
private var _SendBeaker16: ImageVector? = null
