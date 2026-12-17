package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VoicemailShield24: ImageVector
    get() {
        if (_VoicemailShield24 != null) {
            return _VoicemailShield24!!
        }
        _VoicemailShield24 = ImageVector.Builder(
            name = "VoicemailShield24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.75f, 4f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(5.35f)
                arcToRelative(7.65f, 7.65f, 0f, false, true, -1.96f, -1.22f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -1.69f, -0.24f)
                arcTo(3f, 3f, 0f, false, false, 16.18f, 9f)
                lineTo(16f, 9f)
                horizontalLineTo(7.82f)
                arcToRelative(3f, 3f, 0f, true, false, 2.88f, 1.7f)
                lineToRelative(-0.1f, -0.2f)
                horizontalLineToRelative(2.8f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -0.26f, 2.4f)
                curveToRelative(-0.09f, 0.19f, -0.14f, 0.4f, -0.14f, 0.63f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 1.16f, 0.27f, 2.14f, 0.68f, 2.97f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(15.5f)
                close()
                moveTo(16f, 10.5f)
                curveToRelative(0.45f, 0f, 0.85f, 0.2f, 1.12f, 0.5f)
                curveToRelative(-0.68f, 0.45f, -1.6f, 0.89f, -2.62f, 1f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(11.39f, 0.64f)
                curveToRelative(0.68f, 0.58f, 2.2f, 1.7f, 4.11f, 1.87f)
                curveToRelative(0.28f, 0.02f, 0.5f, 0.24f, 0.5f, 0.52f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 4.21f, -4.1f, 5.7f, -4.87f, 5.95f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, -0.26f, 0f)
                curveToRelative(-0.78f, -0.25f, -4.87f, -1.74f, -4.87f, -5.95f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.52f)
                arcToRelative(7.72f, 7.72f, 0f, false, false, 4.12f, -1.87f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.77f, 0f)
                close()
            }
        }.build()
        return _VoicemailShield24!!
    }

@Suppress("ObjectPropertyName")
private var _VoicemailShield24: ImageVector? = null
