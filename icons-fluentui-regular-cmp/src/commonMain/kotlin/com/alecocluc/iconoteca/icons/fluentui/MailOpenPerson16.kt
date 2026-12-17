package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailOpenPerson16: ImageVector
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
                moveTo(2.49f, 6f)
                horizontalLineToRelative(0.01f)
                lineToRelative(-0.4f, -0.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.13f)
                lineTo(8f, 2.57f)
                lineToRelative(5.95f, 3.2f)
                lineToRelative(-0.29f, 0.15f)
                arcToRelative(3f, 3f, 0f, false, true, 0.57f, 0.83f)
                lineToRelative(0.27f, -0.14f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0f, -1.68f)
                lineTo(8.23f, 1.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0f)
                lineTo(1.8f, 4.78f)
                arcTo(1.5f, 1.5f, 0f, false, false, 1f, 6.1f)
                verticalLineTo(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.37f)
                arcToRelative(3.18f, 3.18f, 0f, false, true, -0.33f, -1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6.87f)
                lineToRelative(5.53f, 2.95f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                lineToRelative(0.47f, -0.25f)
                curveToRelative(-0.17f, -0.29f, -0.3f, -0.6f, -0.37f, -0.94f)
                lineToRelative(-0.57f, 0.3f)
                lineTo(2.5f, 6f)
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
