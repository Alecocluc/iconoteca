package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VoicemailShield20: ImageVector
    get() {
        if (_VoicemailShield20 != null) {
            return _VoicemailShield20!!
        }
        _VoicemailShield20 = ImageVector.Builder(
            name = "VoicemailShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.09f)
                curveToRelative(-0.55f, 0.42f, -1.09f, 0.59f, -1.65f, 0.59f)
                curveToRelative(-0.07f, 0f, -0.14f, 0f, -0.2f, 0.02f)
                arcTo(1f, 1f, 0f, false, true, 12f, 10f)
                close()
                moveToRelative(1f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, 1.83f, 1.18f)
                curveToRelative(0.2f, -0.12f, 0.43f, -0.18f, 0.66f, -0.18f)
                horizontalLineToRelative(0.01f)
                curveToRelative(0.37f, 0f, 0.72f, 0.15f, 0.98f, 0.43f)
                curveToRelative(0.5f, 0.54f, 1f, 0.85f, 1.52f, 0.99f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7.23f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, -0.23f, -1.6f)
                verticalLineToRelative(-2.53f)
                curveToRelative(0f, -0.3f, 0.1f, -0.6f, 0.29f, -0.84f)
                arcTo(1.99f, 1.99f, 0f, false, true, 11.27f, 9f)
                horizontalLineTo(8.73f)
                arcTo(2f, 2f, 0f, true, true, 7f, 8f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(2.5f, 11f)
                curveToRelative(-0.04f, 0f, -0.08f, 0f, -0.11f, -0.02f)
                arcToRelative(5.67f, 5.67f, 0f, false, true, -1.76f, -0.98f)
                curveToRelative(-0.35f, -0.3f, -0.64f, -0.63f, -0.88f, -1f)
                arcToRelative(5.15f, 5.15f, 0f, false, true, -0.75f, -2.64f)
                verticalLineTo(11.87f)
                curveToRelative(0f, -0.2f, 0.16f, -0.37f, 0.35f, -0.37f)
                curveToRelative(1.07f, 0f, 2.03f, -0.46f, 2.9f, -1.39f)
                curveToRelative(0.07f, -0.07f, 0.16f, -0.11f, 0.25f, -0.11f)
                reflectiveCurveToRelative(0.18f, 0.04f, 0.24f, 0.11f)
                arcToRelative(3.89f, 3.89f, 0f, false, false, 2.9f, 1.39f)
                curveToRelative(0.2f, 0f, 0.36f, 0.17f, 0.36f, 0.38f)
                verticalLineToRelative(2.48f)
                arcToRelative(5.15f, 5.15f, 0f, false, true, -0.75f, 2.64f)
                curveToRelative(-0.24f, 0.37f, -0.53f, 0.7f, -0.88f, 1f)
                arcToRelative(5.67f, 5.67f, 0f, false, true, -1.87f, 1f)
                close()
            }
        }.build()
        return _VoicemailShield20!!
    }

@Suppress("ObjectPropertyName")
private var _VoicemailShield20: ImageVector? = null
