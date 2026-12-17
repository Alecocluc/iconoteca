package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VoicemailArrowBack16: ImageVector
    get() {
        if (_VoicemailArrowBack16 != null) {
            return _VoicemailArrowBack16!!
        }
        _VoicemailArrowBack16 = ImageVector.Builder(
            name = "VoicemailArrowBack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveTo(9.25f, 4f)
                curveToRelative(0.7f, 0f, 1.3f, 0.41f, 1.59f, 1.01f)
                curveToRelative(0.77f, 0.05f, 1.5f, 0.25f, 2.16f, 0.59f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(1.67f, 1f, 1f, 1.67f, 1f, 2.5f)
                verticalLineTo(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                curveToRelative(0f, -1.93f, 1f, -3.63f, 2.5f, -4.61f)
                arcTo(1.78f, 1.78f, 0f, false, true, 7.68f, 5f)
                horizontalLineTo(6.33f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -1.58f, -1f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(-0.62f, 1.33f)
                curveToRelative(0.3f, -0.11f, 0.62f, -0.2f, 0.95f, -0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.95f, 0.25f)
                close()
                moveTo(10.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.9f, -6.4f)
                lineToRelative(-0.9f, 0.9f)
                horizontalLineToRelative(1.55f)
                arcTo(2.75f, 2.75f, 0f, false, true, 13f, 12.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(8.71f)
                lineToRelative(0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineTo(8.9f, 7.9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _VoicemailArrowBack16!!
    }

@Suppress("ObjectPropertyName")
private var _VoicemailArrowBack16: ImageVector? = null
