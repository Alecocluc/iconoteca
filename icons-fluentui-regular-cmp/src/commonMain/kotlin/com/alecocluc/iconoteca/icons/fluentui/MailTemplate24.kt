package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailTemplate24: ImageVector
    get() {
        if (_MailTemplate24 != null) {
            return _MailTemplate24!!
        }
        _MailTemplate24 = ImageVector.Builder(
            name = "MailTemplate24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(10.5f)
                curveTo(17.55f, 2f, 19f, 3.46f, 19f, 5.25f)
                verticalLineToRelative(4.76f)
                lineToRelative(-0.25f, -0.01f)
                horizontalLineTo(17.5f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(6f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.43f, 0.07f, 0.85f, 0.19f, 1.25f)
                horizontalLineToRelative(-0.94f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineTo(5.25f)
                close()
                moveTo(6.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(8f, 8.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 8.25f)
                close()
                moveToRelative(-1f, 6f)
                curveTo(7f, 12.45f, 8.46f, 11f, 10.25f, 11f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-8.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 7f, 18.75f)
                verticalLineToRelative(-4.5f)
                close()
                moveToRelative(3.25f, -1.75f)
                curveToRelative(-0.5f, 0f, -0.96f, 0.21f, -1.28f, 0.55f)
                lineToRelative(5.53f, 3.56f)
                lineToRelative(5.53f, -3.56f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.28f, -0.55f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(8.5f, 18.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-4.22f)
                lineToRelative(-5.6f, 3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.8f, 0f)
                lineToRelative(-5.6f, -3.6f)
                verticalLineToRelative(4.22f)
                close()
            }
        }.build()
        return _MailTemplate24!!
    }

@Suppress("ObjectPropertyName")
private var _MailTemplate24: ImageVector? = null
