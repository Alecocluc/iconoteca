package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailWarning24: ImageVector
    get() {
        if (_MailWarning24 != null) {
            return _MailWarning24!!
        }
        _MailWarning24 = ImageVector.Builder(
            name = "MailWarning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.16f, 1.83f)
                lineToRelative(-4f, 8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.51f, 12f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.33f, -2.17f)
                lineToRelative(-4f, -8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                close()
                moveTo(18f, 4.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveTo(5.25f, 4f)
                horizontalLineToRelative(8.7f)
                lineToRelative(-0.74f, 1.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.92f, 0f, -1.67f, 0.7f, -1.74f, 1.6f)
                lineToRelative(-0.01f, 0.15f)
                verticalLineToRelative(0.43f)
                lineToRelative(7.9f, 4.15f)
                curveToRelative(0.43f, 0.69f, 1.19f, 1.17f, 2.1f, 1.17f)
                horizontalLineToRelative(0.11f)
                lineToRelative(-1.26f, 0.66f)
                curveToRelative(-0.19f, 0.1f, -0.4f, 0.12f, -0.6f, 0.05f)
                lineToRelative(-0.1f, -0.05f)
                lineTo(3.5f, 9.37f)
                verticalLineToRelative(7.38f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineTo(13f)
                horizontalLineToRelative(1f)
                curveToRelative(0.17f, 0f, 0.34f, -0.02f, 0.5f, -0.05f)
                verticalLineToRelative(3.8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 16.75f)
                verticalLineToRelative(-9.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineTo(5.25f, 4f)
                close()
            }
        }.build()
        return _MailWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _MailWarning24: ImageVector? = null
