package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailProhibited28: ImageVector
    get() {
        if (_MailProhibited28 != null) {
            return _MailProhibited28!!
        }
        _MailProhibited28 = ImageVector.Builder(
            name = "MailProhibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 14f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -2.97f, -0.97f)
                lineToRelative(7f, -7f)
                arcToRelative(5f, 5f, 0f, false, true, -4.03f, 7.97f)
                close()
                moveToRelative(2.97f, -9.03f)
                lineToRelative(-7f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 7f, -7f)
                close()
                moveTo(25f, 13.5f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, -7.85f, 0.71f)
                lineToRelative(-2.8f, 1.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                lineTo(3f, 10.12f)
                verticalLineToRelative(9.81f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6.26f, 23f)
                horizontalLineToRelative(15.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 25f, 19.74f)
                verticalLineTo(13.5f)
                close()
                moveTo(13.43f, 5f)
                horizontalLineTo(6.07f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 8.26f)
                verticalLineToRelative(0.18f)
                lineToRelative(11f, 5.72f)
                lineToRelative(1.7f, -0.88f)
                arcTo(7.48f, 7.48f, 0f, false, true, 13.44f, 5f)
                close()
            }
        }.build()
        return _MailProhibited28!!
    }

@Suppress("ObjectPropertyName")
private var _MailProhibited28: ImageVector? = null
