package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailFishHook48: ImageVector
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
                moveTo(24.82f, 8f)
                horizontalLineTo(10.25f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 14.25f)
                verticalLineToRelative(19.5f)
                curveTo(4f, 37.2f, 6.8f, 40f, 10.25f, 40f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 40f, 44f, 37.2f, 44f, 33.75f)
                verticalLineToRelative(-7.88f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, -2.5f, 1.46f)
                verticalLineToRelative(6.42f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(17.89f)
                lineToRelative(16.91f, 8.98f)
                curveToRelative(0.37f, 0.2f, 0.8f, 0.2f, 1.17f, 0f)
                lineToRelative(5.61f, -2.95f)
                arcToRelative(9.47f, 9.47f, 0f, false, true, -1.14f, -2.23f)
                lineTo(24f, 24.35f)
                lineTo(6.5f, 15.06f)
                verticalLineToRelative(-0.81f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(14.66f)
                arcToRelative(7.03f, 7.03f, 0f, false, true, -0.09f, -2.5f)
                close()
            }
        }.build()
        return _MailFishHook48!!
    }

@Suppress("ObjectPropertyName")
private var _MailFishHook48: ImageVector? = null
