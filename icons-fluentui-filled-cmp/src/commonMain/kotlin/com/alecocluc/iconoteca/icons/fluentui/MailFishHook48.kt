package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailFishHook48: ImageVector
    get() {
        if (_MailFishHook48 != null) {
            return _MailFishHook48!!
        }
        _MailFishHook48 = ImageVector.Builder(
            name = "MailFishHook48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(31.75f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(5f, 2.5f)
                arcTo(5f, 5f, 0f, false, true, 33f, 13.84f)
                verticalLineToRelative(4.66f)
                arcToRelative(5f, 5f, 0f, false, false, 9.98f, 0.5f)
                horizontalLineToRelative(-3.73f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.88f, -2.13f)
                lineToRelative(5f, -5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.13f, 0.88f)
                verticalLineToRelative(5.75f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -15f, 0f)
                verticalLineToRelative(-4.66f)
                arcTo(5f, 5f, 0f, true, true, 36.75f, 9f)
                close()
                moveTo(38f, 28f)
                arcToRelative(9.49f, 9.49f, 0f, false, true, -7.8f, -4.08f)
                lineToRelative(-5.62f, 2.95f)
                curveToRelative(-0.36f, 0.2f, -0.8f, 0.2f, -1.17f, 0f)
                lineTo(4f, 16.57f)
                verticalLineToRelative(17.18f)
                curveTo(4f, 37.2f, 6.8f, 40f, 10.25f, 40f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 40f, 44f, 37.2f, 44f, 33.75f)
                verticalLineToRelative(-7.88f)
                arcTo(9.46f, 9.46f, 0f, false, true, 38f, 28f)
                close()
                moveTo(24.75f, 9f)
                curveToRelative(0f, -0.34f, 0.02f, -0.67f, 0.07f, -1f)
                horizontalLineTo(10.25f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -6.23f, 5.75f)
                lineTo(24f, 24.35f)
                lineToRelative(5.05f, -2.66f)
                curveToRelative(-0.36f, -1f, -0.55f, -2.07f, -0.55f, -3.19f)
                verticalLineToRelative(-3.3f)
                arcTo(7f, 7f, 0f, false, true, 24.75f, 9f)
                close()
            }
        }.build()
        return _MailFishHook48!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook48: ImageVector? = null
