package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailList24: ImageVector
    get() {
        if (_MailList24 != null) {
            return _MailList24!!
        }
        _MailList24 = ImageVector.Builder(
            name = "MailList24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.3f, 9.5f)
                horizontalLineToRelative(0.95f)
                curveToRelative(0.27f, 0f, 0.52f, -0.06f, 0.75f, -0.17f)
                verticalLineToRelative(7.42f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 16.75f)
                verticalLineTo(8.61f)
                lineToRelative(9.65f, 5.05f)
                curveToRelative(0.22f, 0.12f, 0.48f, 0.12f, 0.7f, 0f)
                lineTo(20.3f, 9.5f)
                close()
                moveTo(12.53f, 4f)
                horizontalLineTo(5.06f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.04f, 2.92f)
                lineTo(12f, 12.15f)
                lineToRelative(5.07f, -2.65f)
                horizontalLineToRelative(-3.32f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.22f, -3f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(8.72f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, -1.5f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(13f, 7.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _MailList24!!
    }

@Suppress("ObjectPropertyName")
private var _MailList24: ImageVector? = null
