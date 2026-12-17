package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AlertOn24: ImageVector
    get() {
        if (_AlertOn24 != null) {
            return _AlertOn24!!
        }
        _AlertOn24 = ImageVector.Builder(
            name = "AlertOn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.04f, 19f)
                horizontalLineToRelative(5.92f)
                arcToRelative(3f, 3f, 0f, false, true, -5.92f, 0f)
                close()
                moveTo(12f, 2f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, 7.5f)
                verticalLineToRelative(4f)
                lineToRelative(1.42f, 3.16f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.87f, 1.34f)
                horizontalLineTo(3.95f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.86f, -1.34f)
                lineTo(4.5f, 13.5f)
                verticalLineTo(9.24f)
                arcTo(7.5f, 7.5f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(11f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(23f)
                close()
                moveToRelative(-20f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(19.6f, -5.7f)
                curveToRelative(0.23f, 0.3f, 0.2f, 0.72f, -0.07f, 0.98f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-2f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, -1.13f)
                lineToRelative(0.08f, -0.07f)
                lineToRelative(2f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, 0.15f)
                close()
                moveTo(2.45f, 2.4f)
                lineToRelative(2f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.9f, 1.2f)
                lineToRelative(-2f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.9f, -1.2f)
                close()
            }
        }.build()
        return _AlertOn24!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOn24: ImageVector? = null
