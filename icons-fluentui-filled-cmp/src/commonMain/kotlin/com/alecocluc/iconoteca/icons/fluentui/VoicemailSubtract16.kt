package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VoicemailSubtract16: ImageVector
    get() {
        if (_VoicemailSubtract16 != null) {
            return _VoicemailSubtract16!!
        }
        _VoicemailSubtract16 = ImageVector.Builder(
            name = "VoicemailSubtract16",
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
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _VoicemailSubtract16!!
    }

@Suppress("ObjectPropertyName")
private var _VoicemailSubtract16: ImageVector? = null
