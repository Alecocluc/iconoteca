package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VoicemailArrowSubtract20: ImageVector
    get() {
        if (_VoicemailArrowSubtract20 != null) {
            return _VoicemailArrowSubtract20!!
        }
        _VoicemailArrowSubtract20 = ImageVector.Builder(
            name = "VoicemailArrowSubtract20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 9.6f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5.02f)
                curveToRelative(0.03f, 0.34f, 0.1f, 0.68f, 0.19f, 1f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.26f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.66f)
                close()
                moveTo(9f, 10f)
                arcToRelative(2f, 2f, 0f, false, false, -0.27f, -1f)
                horizontalLineToRelative(2.54f)
                arcToRelative(2f, 2f, 0f, false, false, -0.26f, 1.24f)
                curveToRelative(0.34f, -0.27f, 0.7f, -0.5f, 1.1f, -0.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.33f, -0.44f)
                arcToRelative(5.53f, 5.53f, 0f, false, true, 1.3f, -0.1f)
                arcTo(2f, 2f, 0f, false, false, 13f, 8f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, false, 2f, 2f)
                close()
                moveToRelative(-2f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(12f, 3.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-7f, 0f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _VoicemailArrowSubtract20!!
    }

@Suppress("ObjectPropertyName")
private var _VoicemailArrowSubtract20: ImageVector? = null
