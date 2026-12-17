package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ConferenceRoom20: ImageVector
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
                moveTo(12.49f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(9.6f, 2.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, 0.5f)
                verticalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.5f)
                lineToRelative(7f, -1.51f)
                arcTo(0.5f, 0.5f, 0f, false, false, 17f, 16f)
                verticalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.49f)
                lineToRelative(-7f, -1.5f)
                close()
                moveToRelative(0.4f, 14.87f)
                verticalLineTo(3.12f)
                lineToRelative(6f, 1.29f)
                verticalLineTo(15.6f)
                lineToRelative(-6f, 1.28f)
                close()
                moveTo(8f, 17f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(3f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _ConferenceRoom20!!
    }

@Suppress("ObjectPropertyName")
private var _ConferenceRoom20: ImageVector? = null
