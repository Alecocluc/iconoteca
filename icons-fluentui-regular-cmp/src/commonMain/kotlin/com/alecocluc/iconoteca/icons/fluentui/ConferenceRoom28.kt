package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ConferenceRoom28: ImageVector
    get() {
        if (_ConferenceRoom28 != null) {
            return _ConferenceRoom28!!
        }
        _ConferenceRoom28 = ImageVector.Builder(
            name = "ConferenceRoom28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.9f, 2.01f)
                lineToRelative(11.5f, 2.25f)
                curveToRelative(0.35f, 0.07f, 0.6f, 0.38f, 0.6f, 0.74f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 0.36f, -0.25f, 0.67f, -0.6f, 0.74f)
                lineToRelative(-11.5f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, -0.74f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.47f, 0.43f, -0.83f, 0.9f, -0.74f)
                close()
                moveToRelative(0.6f, 1.65f)
                verticalLineToRelative(20.68f)
                lineToRelative(10f, -1.96f)
                verticalLineTo(5.62f)
                lineToRelative(-10f, -1.96f)
                close()
                moveTo(10f, 4.5f)
                verticalLineTo(6f)
                horizontalLineTo(5.5f)
                verticalLineToRelative(16f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineTo(10f)
                close()
                moveToRelative(5f, 8.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _ConferenceRoom28!!
    }

@Suppress("ObjectPropertyName")
private var _ConferenceRoom28: ImageVector? = null
