package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ConferenceRoom16: ImageVector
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
                moveTo(7.18f, 2.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.42f, -0.1f)
                lineToRelative(5f, 1f)
                curveToRelative(0.23f, 0.05f, 0.4f, 0.25f, 0.4f, 0.49f)
                verticalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.49f)
                lineToRelative(-5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.5f)
                verticalLineTo(2.5f)
                moveTo(10f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.18f, 2.11f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 2.5f)
                close()
            }
        }.build()
        return _ConferenceRoom16!!
    }

@Suppress("ObjectPropertyName")
private var _ConferenceRoom16: ImageVector? = null
