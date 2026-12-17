package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ConferenceRoom24: ImageVector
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
                moveToRelative(10.82f, 2f)
                lineToRelative(0.1f, 0.02f)
                lineToRelative(8.5f, 2f)
                curveToRelative(0.3f, 0.07f, 0.53f, 0.32f, 0.57f, 0.63f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.31f, -0.2f, 0.59f, -0.48f, 0.7f)
                lineToRelative(-0.1f, 0.03f)
                lineToRelative(-8.5f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.91f, -0.63f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.33f, -0.74f, 0.72f, -0.75f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(0.68f, 1.7f)
                verticalLineToRelative(16.6f)
                lineToRelative(7f, -1.64f)
                verticalLineTo(5.34f)
                lineToRelative(-7f, -1.64f)
                close()
                moveTo(9f, 4f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(5.5f)
                verticalLineToRelative(13f)
                horizontalLineTo(9f)
                verticalLineTo(20f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineTo(9f)
                close()
                moveToRelative(5f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _ConferenceRoom24!!
    }

@Suppress("ObjectPropertyName")
private var _ConferenceRoom24: ImageVector? = null
