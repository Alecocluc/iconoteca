package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailMultiple24: ImageVector
    get() {
        if (_MailMultiple24 != null) {
            return _MailMultiple24!!
        }
        _MailMultiple24 = ImageVector.Builder(
            name = "MailMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 7.51f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.59f, 1.5f, 2.74f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineToRelative(-9f)
                curveToRelative(-1.15f, 0f, -2.16f, -0.6f, -2.74f, -1.5f)
                horizontalLineToRelative(11.74f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21f, 16.25f)
                verticalLineTo(7.51f)
                close()
                moveToRelative(-1f, 0.6f)
                verticalLineToRelative(7.64f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 15.75f)
                verticalLineTo(8.11f)
                lineToRelative(8.65f, 4.55f)
                curveToRelative(0.22f, 0.12f, 0.48f, 0.12f, 0.7f, 0f)
                lineTo(20f, 8.11f)
                close()
                moveTo(5.25f, 4f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.52f, 0f, 2.8f, 1.05f, 3.15f, 2.47f)
                lineTo(11f, 11.15f)
                lineTo(2.1f, 6.47f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5.06f, 4f)
                lineTo(5.25f, 4f)
                close()
            }
        }.build()
        return _MailMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _MailMultiple24: ImageVector? = null
