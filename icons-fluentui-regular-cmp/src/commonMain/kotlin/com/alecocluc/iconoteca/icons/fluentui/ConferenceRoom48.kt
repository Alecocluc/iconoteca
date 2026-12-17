package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ConferenceRoom48: ImageVector
    get() {
        if (_ConferenceRoom48 != null) {
            return _ConferenceRoom48!!
        }
        _ConferenceRoom48 = ImageVector.Builder(
            name = "ConferenceRoom48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.5f, 7.78f)
                lineToRelative(14.5f, 3f)
                curveToRelative(0.58f, 0.12f, 1f, 0.63f, 1f, 1.22f)
                verticalLineToRelative(24f)
                curveToRelative(0f, 0.6f, -0.42f, 1.1f, -1f, 1.22f)
                lineToRelative(-14.5f, 3f)
                curveToRelative(-0.77f, 0.16f, -1.5f, -0.43f, -1.5f, -1.22f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.8f, 0.73f, -1.38f, 1.5f, -1.22f)
                close()
                moveTo(18f, 10f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(23f)
                horizontalLineTo(18f)
                verticalLineTo(38f)
                horizontalLineToRelative(-6.75f)
                curveToRelative(-0.65f, 0f, -1.18f, -0.5f, -1.24f, -1.12f)
                lineToRelative(-0.01f, -0.13f)
                verticalLineToRelative(-25.5f)
                curveToRelative(0f, -0.65f, 0.5f, -1.18f, 1.12f, -1.24f)
                lineToRelative(0.13f, -0.01f)
                horizontalLineTo(18f)
                close()
                moveToRelative(5.5f, 0.54f)
                verticalLineToRelative(26.93f)
                lineToRelative(12f, -2.49f)
                verticalLineTo(13.02f)
                lineToRelative(-12f, -2.48f)
                close()
                moveToRelative(3f, 11.96f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _ConferenceRoom48!!
    }

@Suppress("ObjectPropertyName")
private var _ConferenceRoom48: ImageVector? = null
