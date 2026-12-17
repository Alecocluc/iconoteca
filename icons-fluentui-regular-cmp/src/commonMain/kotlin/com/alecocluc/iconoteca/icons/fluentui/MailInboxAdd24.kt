package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailInboxAdd24: ImageVector
    get() {
        if (_MailInboxAdd24 != null) {
            return _MailInboxAdd24!!
        }
        _MailInboxAdd24 = ImageVector.Builder(
            name = "MailInboxAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(17f, 7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(16f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(17f)
                close()
                moveToRelative(2.5f, 7f)
                verticalLineToRelative(-1.73f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, 1.5f, -1.08f)
                verticalLineToRelative(7.56f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 18.75f)
                verticalLineTo(7.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(6.25f, 4f)
                horizontalLineToRelative(4.25f)
                curveToRelative(-0.2f, 0.47f, -0.34f, 0.98f, -0.42f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                lineToRelative(-0.01f, 0.15f)
                verticalLineTo(14f)
                horizontalLineTo(9f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0.15f)
                verticalLineToRelative(-0.15f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineTo(15f, 14f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(-15f, 1.5f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(-3.82f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.48f, 3f)
                horizontalLineTo(12f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.63f, -2.81f)
                lineToRelative(-0.04f, -0.19f)
                horizontalLineTo(4.5f)
                close()
            }
        }.build()
        return _MailInboxAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxAdd24: ImageVector? = null
