package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailWarning28: ImageVector
    get() {
        if (_MailWarning28 != null) {
            return _MailWarning28!!
        }
        _MailWarning28 = ImageVector.Builder(
            name = "MailWarning28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.66f, 15.42f)
                curveToRelative(0.21f, 0.1f, 0.47f, 0.1f, 0.68f, 0f)
                lineToRelative(1f, -0.5f)
                curveToRelative(0.2f, 0.05f, 0.42f, 0.08f, 0.66f, 0.08f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(4.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 23f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
                verticalLineToRelative(-9.8f)
                lineToRelative(11.66f, 5.97f)
                close()
                moveToRelative(6f, -13.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.68f, 0f)
                lineToRelative(5f, 10f)
                curveToRelative(0.5f, 1f, -0.22f, 2.18f, -1.34f, 2.18f)
                horizontalLineTo(16f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.34f, -2.18f)
                lineToRelative(5f, -10f)
                close()
                moveToRelative(-5.89f, 9.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.14f, 2.49f)
                lineTo(2f, 7.76f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.74f, 4f)
                horizontalLineToRelative(11.71f)
                lineToRelative(-3.69f, 7.37f)
                close()
                moveTo(21f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 21f, 4f)
                close()
            }
        }.build()
        return _MailWarning28!!
    }

@Suppress("ObjectPropertyName")
private var _MailWarning28: ImageVector? = null
