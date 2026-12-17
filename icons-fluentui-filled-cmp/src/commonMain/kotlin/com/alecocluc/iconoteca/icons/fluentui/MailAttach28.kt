package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailAttach28: ImageVector
    get() {
        if (_MailAttach28 != null) {
            return _MailAttach28!!
        }
        _MailAttach28 = ImageVector.Builder(
            name = "MailAttach28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.4f, 15.07f)
                lineToRelative(4.6f, -4.6f)
                verticalLineToRelative(9.27f)
                arcTo(3.25f, 3.25f, 0f, false, true, 21.92f, 23f)
                horizontalLineTo(6.24f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.23f, -3.06f)
                lineTo(3f, 19.74f)
                verticalLineToRelative(-9.62f)
                lineToRelative(10.65f, 5.54f)
                curveToRelative(0.22f, 0.11f, 0.48f, 0.11f, 0.7f, 0f)
                lineToRelative(1.43f, -0.75f)
                lineToRelative(0.14f, 0.16f)
                arcToRelative(3.17f, 3.17f, 0f, false, false, 4.49f, 0f)
                close()
                moveTo(6.26f, 5f)
                horizontalLineToRelative(11.27f)
                lineTo(14.51f, 8f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.07f, 2.98f)
                arcToRelative(3.17f, 3.17f, 0f, false, false, -0.5f, 2.6f)
                lineToRelative(-1.08f, 0.56f)
                lineTo(3f, 8.43f)
                verticalLineToRelative(-0.18f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6.06f, 5f)
                horizontalLineToRelative(0.19f)
                close()
                moveToRelative(15.7f, -0.9f)
                lineToRelative(-5.67f, 5.68f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.95f, 4.1f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, 2.94f, 2.94f)
                lineToRelative(-6.25f, 6.26f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, -0.95f, -0.95f)
                lineToRelative(5.08f, -5.07f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-5.08f, 5.07f)
                arcToRelative(2.17f, 2.17f, 0f, false, false, 3.07f, 3.07f)
                lineToRelative(6.25f, -6.26f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, -5.06f, -5.06f)
                lineToRelative(-5.67f, 5.68f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(5.67f, -5.68f)
                close()
            }
        }.build()
        return _MailAttach28!!
    }

@Suppress("ObjectPropertyName")
private var _MailAttach28: ImageVector? = null
