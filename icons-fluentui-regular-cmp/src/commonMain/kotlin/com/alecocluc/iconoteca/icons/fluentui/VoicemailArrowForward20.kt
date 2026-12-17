package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VoicemailArrowForward20: ImageVector
    get() {
        if (_VoicemailArrowForward20 != null) {
            return _VoicemailArrowForward20!!
        }
        _VoicemailArrowForward20 = ImageVector.Builder(
            name = "VoicemailArrowForward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.73f, 9f)
                arcTo(2f, 2f, 0f, true, true, 7f, 8f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 1.74f, 1f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, -1.3f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, false, -1.33f, 0.45f)
                curveToRelative(-0.4f, 0.19f, -0.76f, 0.42f, -1.1f, 0.7f)
                arcTo(2.02f, 2.02f, 0f, false, true, 11.27f, 9f)
                horizontalLineTo(8.73f)
                close()
                moveTo(6f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(11f, -4f)
                verticalLineToRelative(3.6f)
                curveToRelative(0.36f, 0.18f, 0.7f, 0.4f, 1f, 0.66f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.2f)
                curveToRelative(-0.08f, -0.32f, -0.15f, -0.66f, -0.18f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(-7f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(5.4f, -2.6f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineTo(16.1f, 16.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.9f, -0.9f)
                horizontalLineToRelative(-1.55f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, -2.75f)
                horizontalLineToRelative(1.54f)
                lineToRelative(-0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _VoicemailArrowForward20!!
    }

@Suppress("ObjectPropertyName")
private var _VoicemailArrowForward20: ImageVector? = null
