package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailReadMultiple32: ImageVector
    get() {
        if (_MailReadMultiple32 != null) {
            return _MailReadMultiple32!!
        }
        _MailReadMultiple32 = ImageVector.Builder(
            name = "MailReadMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0f)
                lineToRelative(9.49f, 5.43f)
                curveToRelative(0.16f, 0.09f, 0.32f, 0.2f, 0.46f, 0.32f)
                lineTo(14.5f, 14.85f)
                lineTo(4.05f, 8.88f)
                arcToRelative(3f, 3f, 0f, false, true, 0.46f, -0.32f)
                lineToRelative(9.5f, -5.43f)
                close()
                moveToRelative(11.95f, 7.48f)
                arcToRelative(3f, 3f, 0f, false, true, 0.05f, 0.55f)
                verticalLineToRelative(8.34f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-14f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 19.5f)
                verticalLineToRelative(-8.34f)
                arcToRelative(3f, 3f, 0f, false, true, 0.05f, -0.55f)
                lineTo(14f, 16.87f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0f)
                lineToRelative(10.95f, -6.26f)
                close()
                moveTo(7.25f, 25.5f)
                curveToRelative(0.81f, 1.2f, 2.19f, 2f, 3.75f, 2f)
                horizontalLineToRelative(11.5f)
                arcToRelative(7f, 7f, 0f, false, false, 7f, -7f)
                verticalLineToRelative(-7.34f)
                arcToRelative(3f, 3f, 0f, false, false, -1.51f, -2.6f)
                lineToRelative(-0.49f, -0.28f)
                verticalLineTo(20.5f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(7.26f)
                close()
            }
        }.build()
        return _MailReadMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _MailReadMultiple32: ImageVector? = null
