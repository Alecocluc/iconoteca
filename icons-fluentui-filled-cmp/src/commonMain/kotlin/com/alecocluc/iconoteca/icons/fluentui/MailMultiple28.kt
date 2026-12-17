package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailMultiple28: ImageVector
    get() {
        if (_MailMultiple28 != null) {
            return _MailMultiple28!!
        }
        _MailMultiple28 = ImageVector.Builder(
            name = "MailMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 9.6f)
                verticalLineToRelative(8.15f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 17.75f)
                verticalLineTo(9.61f)
                lineToRelative(9.65f, 5.05f)
                curveToRelative(0.22f, 0.12f, 0.48f, 0.12f, 0.7f, 0f)
                lineTo(23f, 9.61f)
                close()
                moveTo(6.25f, 5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.23f, 2.92f)
                lineTo(13f, 13.15f)
                lineTo(3.02f, 7.92f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.04f, -2.91f)
                lineTo(6.25f, 5f)
                close()
                moveToRelative(-0.24f, 17f)
                curveToRelative(0.58f, 0.9f, 1.59f, 1.5f, 2.74f, 1.5f)
                horizontalLineToRelative(11.5f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.15f, -0.6f, -2.16f, -1.5f, -2.74f)
                verticalLineToRelative(10.24f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.25f, 22f)
                horizontalLineTo(6.01f)
                close()
            }
        }.build()
        return _MailMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _MailMultiple28: ImageVector? = null
