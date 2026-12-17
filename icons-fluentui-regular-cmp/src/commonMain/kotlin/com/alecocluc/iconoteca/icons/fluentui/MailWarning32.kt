package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailWarning32: ImageVector
    get() {
        if (_MailWarning32 != null) {
            return _MailWarning32!!
        }
        _MailWarning32 = ImageVector.Builder(
            name = "MailWarning32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.46f, 7f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 9.5f)
                verticalLineToRelative(0.9f)
                lineToRelative(12f, 6.46f)
                lineTo(19.46f, 15f)
                horizontalLineToRelative(4.22f)
                lineToRelative(-7.2f, 3.88f)
                arcToRelative(1f, 1f, 0f, false, true, -0.95f, 0f)
                lineTo(4f, 12.68f)
                verticalLineToRelative(9.82f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 25f)
                horizontalLineToRelative(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.17f, 0f, 0.34f, -0.02f, 0.5f, -0.05f)
                verticalLineToRelative(7.55f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(13.96f)
                lineToRelative(-1f, 2f)
                close()
                moveToRelative(3.7f, -5.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.68f, 0f)
                lineToRelative(5f, 9.99f)
                curveToRelative(0.5f, 1f, -0.22f, 2.18f, -1.34f, 2.18f)
                horizontalLineToRelative(-10f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.34f, -2.18f)
                lineToRelative(5f, -10f)
                close()
                moveTo(24.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _MailWarning32!!
    }

@Suppress("ObjectPropertyName")
private var _MailWarning32: ImageVector? = null
