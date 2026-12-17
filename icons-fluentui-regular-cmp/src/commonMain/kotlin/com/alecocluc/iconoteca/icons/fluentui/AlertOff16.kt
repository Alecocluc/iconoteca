package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertOff16: ImageVector
    get() {
        if (_AlertOff16 != null) {
            return _AlertOff16!!
        }
        _AlertOff16 = ImageVector.Builder(
            name = "AlertOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.3f, 12f)
                lineToRelative(2.85f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.9f, 4.62f)
                arcTo(4.48f, 4.48f, 0f, false, false, 3.5f, 6.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(-0.96f, 2.41f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 12f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                horizontalLineToRelative(1.3f)
                close()
                moveToRelative(-1f, -1f)
                horizontalLineTo(3.73f)
                lineToRelative(0.72f, -1.82f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4.5f, 9f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.39f, 0.06f, -0.76f, 0.18f, -1.11f)
                lineTo(10.3f, 11f)
                close()
                moveTo(8f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveToRelative(3.69f, -3.43f)
                lineToRelative(-0.15f, -0.39f)
                arcTo(0.5f, 0.5f, 0f, false, true, 11.5f, 9f)
                verticalLineTo(6.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.64f, -2.77f)
                lineToRelative(-0.72f, -0.7f)
                arcTo(4.5f, 4.5f, 0f, false, true, 12.5f, 6.5f)
                verticalLineToRelative(2.4f)
                lineToRelative(0.96f, 2.4f)
                lineToRelative(0.02f, 0.05f)
                lineToRelative(-1.79f, -1.8f)
                close()
            }
        }.build()
        return _AlertOff16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertOff16: ImageVector? = null
