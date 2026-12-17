package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ConferenceRoom16: ImageVector
    get() {
        if (_ConferenceRoom16 != null) {
            return _ConferenceRoom16!!
        }
        _ConferenceRoom16 = ImageVector.Builder(
            name = "ConferenceRoom16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(7.6f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, 0.49f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.49f)
                lineToRelative(5f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.5f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.49f)
                lineToRelative(-5f, -1f)
                close()
                moveTo(8f, 12.89f)
                verticalLineTo(3.1f)
                lineToRelative(4f, 0.8f)
                verticalLineToRelative(8.18f)
                lineToRelative(-4f, 0.8f)
                close()
                moveToRelative(-2f, 0.1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _ConferenceRoom16!!
    }

@Suppress("ObjectPropertyName")
private var _ConferenceRoom16: ImageVector? = null
