package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailTemplate48: ImageVector
    get() {
        if (_MailTemplate48 != null) {
            return _MailTemplate48!!
        }
        _MailTemplate48 = ImageVector.Builder(
            name = "MailTemplate48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 28.25f)
                verticalLineToRelative(9.5f)
                curveTo(44f, 41.2f, 41.2f, 44f, 37.75f, 44f)
                horizontalLineToRelative(-15.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 16f, 37.75f)
                verticalLineToRelative(-9.78f)
                lineToRelative(13.35f, 8.1f)
                curveToRelative(0.4f, 0.24f, 0.9f, 0.24f, 1.3f, 0f)
                lineToRelative(13.34f, -8.1f)
                lineToRelative(0.01f, 0.28f)
                close()
                moveTo(32.75f, 4f)
                curveTo(36.2f, 4f, 39f, 6.8f, 39f, 10.25f)
                verticalLineToRelative(9.84f)
                arcToRelative(8.3f, 8.3f, 0f, false, false, -1.25f, -0.09f)
                horizontalLineToRelative(-15.5f)
                arcTo(8.25f, 8.25f, 0f, false, false, 14f, 28.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.42f, 0.03f, 0.84f, 0.1f, 1.25f)
                horizontalLineToRelative(-3.85f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 32.75f)
                verticalLineToRelative(-22.5f)
                curveTo(4f, 6.8f, 6.8f, 4f, 10.25f, 4f)
                horizontalLineToRelative(22.5f)
                close()
                moveToRelative(5f, 18f)
                curveToRelative(2.44f, 0f, 4.55f, 1.4f, 5.58f, 3.44f)
                lineTo(30f, 33.54f)
                lineToRelative(-13.33f, -8.1f)
                arcTo(6.25f, 6.25f, 0f, false, true, 22.25f, 22f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(-20.5f, -7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-13.5f)
                close()
                moveToRelative(-5f, -5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(18.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-18.5f)
                close()
            }
        }.build()
        return _MailTemplate48!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate48: ImageVector? = null
