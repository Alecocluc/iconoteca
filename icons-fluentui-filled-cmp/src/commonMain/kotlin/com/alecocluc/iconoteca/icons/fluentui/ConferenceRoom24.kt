package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ConferenceRoom24: ImageVector
    get() {
        if (_ConferenceRoom24 != null) {
            return _ConferenceRoom24!!
        }
        _ConferenceRoom24 = ImageVector.Builder(
            name = "ConferenceRoom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.6f, 2.01f)
                lineToRelative(9f, 2f)
                curveToRelative(0.23f, 0.05f, 0.4f, 0.25f, 0.4f, 0.49f)
                verticalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.5f)
                lineToRelative(-9f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.5f)
                verticalLineToRelative(-19f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, -0.49f)
                close()
                moveTo(9f, 4f)
                verticalLineToRelative(16f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineTo(9f)
                close()
                moveToRelative(4f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _ConferenceRoom24!!
    }

@Suppress("ObjectPropertyName")
private var _ConferenceRoom24: ImageVector? = null
