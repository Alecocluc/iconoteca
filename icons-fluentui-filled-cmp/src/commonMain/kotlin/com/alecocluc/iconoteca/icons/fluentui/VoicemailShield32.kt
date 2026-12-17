package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VoicemailShield32: ImageVector
    get() {
        if (_VoicemailShield32 != null) {
            return _VoicemailShield32!!
        }
        _VoicemailShield32 = ImageVector.Builder(
            name = "VoicemailShield32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 18f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(8f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, 0.03f, 0.37f)
                curveToRelative(1.3f, -0.26f, 2.54f, -0.71f, 3.72f, -1.35f)
                arcTo(2f, 2f, 0f, false, false, 19f, 16f)
                close()
                moveToRelative(-2f, 0f)
                curveToRelative(0f, 0.36f, 0.05f, 0.7f, 0.13f, 1.03f)
                arcToRelative(2f, 2f, 0f, false, false, -0.63f, 1.46f)
                verticalLineToRelative(4.03f)
                arcTo(9.33f, 9.33f, 0f, false, false, 18.18f, 28f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 24.75f)
                verticalLineTo(7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(21.5f)
                curveTo(28.55f, 4f, 30f, 5.46f, 30f, 7.25f)
                verticalLineToRelative(8.89f)
                arcToRelative(13.2f, 13.2f, 0f, false, true, -3.9f, -1.8f)
                arcToRelative(2f, 2f, 0f, false, false, -1.6f, -0.28f)
                arcTo(4f, 4f, 0f, false, false, 21f, 12f)
                horizontalLineTo(11f)
                arcToRelative(4f, 4f, 0f, true, false, 3.46f, 2f)
                horizontalLineToRelative(3.08f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -0.54f, 2f)
                close()
                moveToRelative(14.57f, 2f)
                arcToRelative(15.52f, 15.52f, 0f, false, true, -2.57f, -0.6f)
                arcToRelative(15.3f, 15.3f, 0f, false, true, -3.72f, -1.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, 0f)
                arcToRelative(15.07f, 15.07f, 0f, false, true, -6.3f, 2.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.42f, 0.5f)
                verticalLineToRelative(4.02f)
                arcToRelative(7.83f, 7.83f, 0f, false, false, 3.17f, 6.45f)
                curveToRelative(1f, 0.78f, 2.2f, 1.44f, 3.65f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0f)
                curveTo(29.69f, 29.23f, 32f, 26.4f, 32f, 22.52f)
                verticalLineToRelative(-4.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.49f)
                close()
            }
        }.build()
        return _VoicemailShield32!!
    }

@Suppress("ObjectPropertyName")
private var _VoicemailShield32: ImageVector? = null
