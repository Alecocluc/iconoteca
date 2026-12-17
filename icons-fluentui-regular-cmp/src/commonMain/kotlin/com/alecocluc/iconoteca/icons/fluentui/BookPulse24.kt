package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookPulse24: ImageVector
    get() {
        if (_BookPulse24 != null) {
            return _BookPulse24!!
        }
        _BookPulse24 = ImageVector.Builder(
            name = "BookPulse24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.7f, 7.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.37f, -0.05f)
                lineTo(8.79f, 10.5f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.54f, -0.16f, 0.67f, -0.41f)
                lineToRelative(1.02f, -2.05f)
                lineToRelative(2.12f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.34f, 0.09f)
                lineTo(15.93f, 12f)
                horizontalLineToRelative(0.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(15.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.37f)
                lineToRelative(-1f, 1.7f)
                lineToRelative(-2.16f, -5.11f)
                close()
                moveTo(6.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 22f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(14.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18f, 2f)
                horizontalLineTo(6.5f)
                close()
                moveTo(19f, 18f)
                horizontalLineTo(5.5f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _BookPulse24!!
    }

@Suppress("ObjectPropertyName")
private var _BookPulse24: ImageVector? = null
