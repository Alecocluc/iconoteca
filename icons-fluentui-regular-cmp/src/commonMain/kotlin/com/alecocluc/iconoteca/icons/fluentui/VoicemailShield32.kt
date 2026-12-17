package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VoicemailShield32: ImageVector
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
                moveTo(15f, 16f)
                arcToRelative(4f, 4f, 0f, true, true, -4f, -4f)
                horizontalLineToRelative(10f)
                arcToRelative(4f, 4f, 0f, false, true, 3.5f, 2.06f)
                arcToRelative(2f, 2f, 0f, false, false, -0.6f, 0.27f)
                curveToRelative(-0.38f, 0.26f, -0.77f, 0.48f, -1.15f, 0.7f)
                arcToRelative(2f, 2f, 0f, false, false, -3.72f, 1.34f)
                arcToRelative(14f, 14f, 0f, false, true, -0.81f, 0.14f)
                arcToRelative(2f, 2f, 0f, false, false, -1.09f, 0.52f)
                arcToRelative(4f, 4f, 0f, false, true, 0.4f, -3.03f)
                horizontalLineToRelative(-3.07f)
                curveToRelative(0.35f, 0.59f, 0.54f, 1.27f, 0.54f, 2f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(28f, 7.25f)
                verticalLineToRelative(8.15f)
                arcToRelative(13.4f, 13.4f, 0f, false, false, 2f, 0.74f)
                verticalLineTo(7.25f)
                curveTo(30f, 5.45f, 28.54f, 4f, 26.75f, 4f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(17.5f)
                curveTo(2f, 26.55f, 3.46f, 28f, 5.25f, 28f)
                horizontalLineToRelative(12.93f)
                arcToRelative(9.43f, 9.43f, 0f, false, true, -1.07f, -2f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 26f, 4f, 25.44f, 4f, 24.75f)
                verticalLineTo(7.25f)
                curveTo(4f, 6.56f, 4.56f, 6f, 5.25f, 6f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
                moveTo(31.57f, 18f)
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
