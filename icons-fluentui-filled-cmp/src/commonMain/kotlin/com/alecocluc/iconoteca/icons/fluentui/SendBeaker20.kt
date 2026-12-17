package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SendBeaker20: ImageVector
    get() {
        if (_SendBeaker20 != null) {
            return _SendBeaker20!!
        }
        _SendBeaker20 = ImageVector.Builder(
            name = "SendBeaker20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.72f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.58f)
                lineToRelative(1.5f, 5.62f)
                curveToRelative(0.05f, 0.19f, 0.2f, 0.33f, 0.4f, 0.36f)
                lineToRelative(6.85f, 1.14f)
                curveToRelative(0.28f, 0.05f, 0.28f, 0.45f, 0f, 0.5f)
                lineToRelative(-6.85f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.36f)
                lineToRelative(-1.5f, 5.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.58f)
                lineToRelative(9.74f, -4.87f)
                arcTo(1.5f, 1.5f, 0f, false, true, 13.5f, 10f)
                horizontalLineToRelative(4.11f)
                lineToRelative(0.11f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.9f)
                lineToRelative(-15f, -7.5f)
                close()
                moveTo(17f, 14.4f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, 0.92f)
                lineToRelative(0.35f, 0.68f)
                horizontalLineToRelative(-4.14f)
                lineToRelative(0.35f, -0.67f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, -0.92f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.4f)
                close()
                moveTo(12.9f, 17f)
                lineToRelative(-0.8f, 1.54f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, 1.46f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, false, 0.89f, -1.46f)
                lineToRelative(-0.8f, -1.54f)
                horizontalLineTo(12.9f)
                close()
            }
        }.build()
        return _SendBeaker20!!
    }

@Suppress("ObjectPropertyName")
private var _SendBeaker20: ImageVector? = null
