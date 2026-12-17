package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ConferenceRoom20: ImageVector
    get() {
        if (_ConferenceRoom20 != null) {
            return _ConferenceRoom20!!
        }
        _ConferenceRoom20 = ImageVector.Builder(
            name = "ConferenceRoom20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.19f, 2.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.1f)
                lineToRelative(7f, 1.5f)
                curveToRelative(0.23f, 0.05f, 0.4f, 0.25f, 0.4f, 0.5f)
                verticalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.48f)
                lineToRelative(-7f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.49f)
                verticalLineToRelative(-15f)
                curveToRelative(0f, -0.15f, 0.07f, -0.3f, 0.19f, -0.39f)
                close()
                moveToRelative(3.31f, 7.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveTo(8f, 3f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(16.5f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _ConferenceRoom20!!
    }

@Suppress("ObjectPropertyName")
private var _ConferenceRoom20: ImageVector? = null
