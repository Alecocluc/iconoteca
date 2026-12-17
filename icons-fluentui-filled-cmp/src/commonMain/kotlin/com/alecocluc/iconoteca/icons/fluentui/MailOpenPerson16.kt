package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailOpenPerson16: ImageVector
    get() {
        if (_MailOpenPerson16 != null) {
            return _MailOpenPerson16!!
        }
        _MailOpenPerson16 = ImageVector.Builder(
            name = "MailOpenPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.24f, 1.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.48f, 0f)
                lineTo(1.8f, 4.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.57f, 0.54f)
                horizontalLineToRelative(0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.03f, 0.02f)
                lineToRelative(0.28f, 0.15f)
                lineTo(8f, 8.93f)
                lineToRelative(0.57f, -0.3f)
                arcTo(3.01f, 3.01f, 0f, false, true, 11.5f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.16f, 0.92f)
                lineToRelative(1.12f, -0.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.57f, -0.54f)
                lineTo(8.24f, 1.56f)
                close()
                moveTo(1f, 6.33f)
                lineToRelative(0.08f, 0.04f)
                lineToRelative(6.78f, 3.65f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, 0.08f, 0.47f)
                lineToRelative(-0.3f, 0.33f)
                verticalLineToRelative(0.01f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7f, 12.5f)
                curveToRelative(0f, 0.51f, 0.12f, 1.03f, 0.37f, 1.5f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6.33f)
                close()
                moveTo(13.5f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(8f, 13.75f, 8f, 12.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _MailOpenPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _MailOpenPerson16: ImageVector? = null
