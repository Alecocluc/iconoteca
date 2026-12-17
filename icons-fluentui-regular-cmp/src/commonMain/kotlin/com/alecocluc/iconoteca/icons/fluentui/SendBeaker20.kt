package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SendBeaker20: ImageVector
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
                moveTo(2.18f, 1.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.06f)
                lineTo(17.5f, 10f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.21f, -0.05f)
                lineToRelative(-14.01f, -7f)
                lineTo(4.88f, 9f)
                horizontalLineToRelative(6.62f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(4.88f)
                lineToRelative(-1.61f, 6.06f)
                lineTo(12f, 11.69f)
                curveToRelative(0.04f, 0.35f, 0.2f, 0.66f, 0.45f, 0.89f)
                lineToRelative(-9.74f, 4.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.58f)
                lineTo(3.98f, 9.5f)
                lineTo(2.02f, 2.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.52f)
                close()
                moveToRelative(0.54f, -0.06f)
                lineTo(17.51f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.21f, -0.95f)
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
