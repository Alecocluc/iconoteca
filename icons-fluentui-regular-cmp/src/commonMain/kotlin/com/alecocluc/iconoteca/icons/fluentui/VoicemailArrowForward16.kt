package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VoicemailArrowForward16: ImageVector
    get() {
        if (_VoicemailArrowForward16 != null) {
            return _VoicemailArrowForward16!!
        }
        _VoicemailArrowForward16 = ImageVector.Builder(
            name = "VoicemailArrowForward16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.33f, 5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -1.58f, -1f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.7f, 0f, 1.3f, 0.41f, 1.59f, 1.01f)
                arcToRelative(5.59f, 5.59f, 0f, false, false, -1.26f, 0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.95f, 0.25f)
                curveToRelative(-0.4f, 0.14f, -0.77f, 0.33f, -1.12f, 0.56f)
                arcTo(1.78f, 1.78f, 0f, false, true, 7.67f, 5f)
                horizontalLineTo(6.33f)
                close()
                moveTo(4f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                close()
                moveToRelative(8f, -3.25f)
                verticalLineToRelative(2.7f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.24f, 1f, 0.4f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(1.67f, 1f, 1f, 1.67f, 1f, 2.5f)
                verticalLineTo(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                curveToRelative(0f, -0.34f, 0.03f, -0.68f, 0.1f, -1f)
                horizontalLineTo(2.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 9f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveTo(10.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(0.9f, -6.4f)
                lineToRelative(0.9f, 0.9f)
                horizontalLineToRelative(-1.55f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8f, 12.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(1.54f)
                lineToRelative(-0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, 0.7f)
                lineToRelative(1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineTo(12.1f, 7.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                close()
            }
        }.build()
        return _VoicemailArrowForward16!!
    }

@Suppress("ObjectPropertyName")
private var _VoicemailArrowForward16: ImageVector? = null
