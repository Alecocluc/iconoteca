package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailMultiple20: ImageVector
    get() {
        if (_MailMultiple20 != null) {
            return _MailMultiple20!!
        }
        _MailMultiple20 = ImageVector.Builder(
            name = "MailMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(9.25f, 9.93f)
                lineTo(15f, 6.96f)
                verticalLineToRelative(5.54f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 12.5f)
                verticalLineTo(6.96f)
                lineToRelative(5.75f, 2.97f)
                lineToRelative(0.08f, 0.04f)
                curveToRelative(0.14f, 0.05f, 0.3f, 0.04f, 0.42f, -0.04f)
                close()
                moveTo(4.5f, 4f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.3f)
                lineTo(9f, 8.92f)
                lineTo(3f, 5.8f)
                verticalLineToRelative(-0.3f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                close()
                moveToRelative(2f, 13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _MailMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _MailMultiple20: ImageVector? = null
