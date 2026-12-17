package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailWarning24: ImageVector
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
                moveToRelative(4f, 3f)
                horizontalLineToRelative(-7.88f)
                lineToRelative(-1.27f, 0.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(2f, 8.61f)
                verticalLineToRelative(8.32f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineToRelative(13.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 22f, 16.74f)
                verticalLineToRelative(-3.8f)
                curveToRelative(-0.16f, 0.03f, -0.33f, 0.05f, -0.5f, 0.05f)
                close()
                moveTo(5.25f, 4f)
                horizontalLineToRelative(8.7f)
                lineToRelative(-2.68f, 5.38f)
                curveToRelative(-0.42f, 0.84f, -0.32f, 1.76f, 0.12f, 2.46f)
                lineTo(2.02f, 6.92f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.04f, -2.91f)
                lineTo(5.25f, 4f)
                close()
            }
        }.build()
        return _MailWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _MailWarning24: ImageVector? = null
