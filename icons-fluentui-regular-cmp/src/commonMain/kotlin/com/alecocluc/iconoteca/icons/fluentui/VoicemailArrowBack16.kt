package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VoicemailArrowBack16: ImageVector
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
                moveTo(6.5f, 5.75f)
                curveToRelative(0f, -0.27f, -0.06f, -0.52f, -0.17f, -0.75f)
                horizontalLineToRelative(1.34f)
                arcToRelative(1.74f, 1.74f, 0f, false, false, -0.16f, 0.89f)
                curveToRelative(0.35f, -0.23f, 0.72f, -0.42f, 1.12f, -0.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.95f, -0.25f)
                arcTo(5.54f, 5.54f, 0f, false, true, 10.84f, 5f)
                arcTo(1.75f, 1.75f, 0f, false, false, 9.25f, 4f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.75f, 1.75f, 0f, true, false, 6.5f, 5.75f)
                close()
                moveToRelative(-1.75f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(12f, 5.2f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(9f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.6f)
                curveToRelative(-0.07f, 0.32f, -0.1f, 0.66f, -0.1f, 1f)
                horizontalLineTo(2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 9f)
                verticalLineTo(2.5f)
                curveTo(1f, 1.67f, 1.67f, 1f, 2.5f, 1f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3.1f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                close()
                moveToRelative(3f, 5.3f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(9.6f, 7.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(7.15f, 9.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineTo(8.9f, 12.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.9f, -0.9f)
                horizontalLineToRelative(1.55f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineTo(8.71f)
                lineToRelative(0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _VoicemailArrowBack16!!
    }

@Suppress("ObjectPropertyName")
private var _VoicemailArrowBack16: ImageVector? = null
