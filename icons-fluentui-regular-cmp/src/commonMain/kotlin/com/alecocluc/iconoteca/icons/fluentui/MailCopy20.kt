package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailCopy20: ImageVector
    get() {
        if (_MailCopy20 != null) {
            return _MailCopy20!!
        }
        _MailCopy20 = ImageVector.Builder(
            name = "MailCopy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 5.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 12.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(6.75f, 4.43f)
                lineTo(5f, 6.96f)
                verticalLineToRelative(5.54f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6.96f)
                lineToRelative(-5.75f, 2.97f)
                lineToRelative(-0.08f, 0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, -0.04f)
                close()
                moveTo(15.5f, 4f)
                horizontalLineToRelative(-9f)
                curveTo(5.67f, 4f, 5f, 4.67f, 5f, 5.5f)
                verticalLineToRelative(0.3f)
                lineToRelative(6f, 3.12f)
                lineToRelative(6f, -3.12f)
                verticalLineToRelative(-0.3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(-2f, 13f)
                curveToRelative(0.82f, 0f, 1.54f, -0.4f, 2f, -1f)
                horizontalLineToRelative(-9f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 12.5f)
                verticalLineToRelative(-7f)
                curveToRelative(-0.6f, 0.46f, -1f, 1.18f, -1f, 2f)
                verticalLineToRelative(5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 17f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _MailCopy20!!
    }

@Suppress("ObjectPropertyName")
private var _MailCopy20: ImageVector? = null
