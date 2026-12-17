package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailClock32: ImageVector
    get() {
        if (_MailClock32 != null) {
            return _MailClock32!!
        }
        _MailClock32 = ImageVector.Builder(
            name = "MailClock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 16.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
                moveTo(22.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(23.5f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(14f, 9f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, 3.45f, 7.08f)
                lineToRelative(-1.45f, 0.78f)
                lineToRelative(-12.52f, -6.74f)
                lineTo(2f, 9.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(8.44f)
                arcTo(8.96f, 8.96f, 0f, false, false, 14f, 9f)
                close()
                moveToRelative(2.47f, 9.88f)
                lineToRelative(2.99f, -1.6f)
                arcTo(8.97f, 8.97f, 0f, false, false, 30f, 14.66f)
                verticalLineToRelative(7.84f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineTo(11.59f)
                lineToRelative(0.51f, 0.28f)
                lineToRelative(13.02f, 7.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                close()
            }
        }.build()
        return _MailClock32!!
    }

@Suppress("ObjectPropertyName")
private var _MailClock32: ImageVector? = null
