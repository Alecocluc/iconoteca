package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInboxAll24: ImageVector
    get() {
        if (_MailInboxAll24 != null) {
            return _MailInboxAll24!!
        }
        _MailInboxAll24 = ImageVector.Builder(
            name = "MailInboxAll24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                horizontalLineToRelative(11.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.24f, 3.07f)
                lineToRelative(0.01f, 0.18f)
                verticalLineToRelative(11.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 17.75f)
                verticalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(6.25f, 3f)
                close()
                moveToRelative(2.08f, 11.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineTo(14.5f)
                horizontalLineToRelative(-3.82f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.48f, 3f)
                horizontalLineTo(12f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.63f, -2.81f)
                lineToRelative(-0.04f, -0.19f)
                close()
                moveToRelative(9.42f, -10f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                lineToRelative(-0.01f, 0.15f)
                verticalLineTo(13f)
                horizontalLineTo(9f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0.15f)
                verticalLineToRelative(-0.15f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineTo(15f, 13f)
                horizontalLineToRelative(4.5f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.92f, -0.7f, -1.67f, -1.6f, -1.74f)
                lineToRelative(-0.15f, -0.01f)
                close()
                moveToRelative(-11f, 5f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(10.6f)
                horizontalLineToRelative(-10.5f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(10.6f)
                horizontalLineToRelative(-10.5f)
                close()
            }
        }.build()
        return _MailInboxAll24!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxAll24: ImageVector? = null
