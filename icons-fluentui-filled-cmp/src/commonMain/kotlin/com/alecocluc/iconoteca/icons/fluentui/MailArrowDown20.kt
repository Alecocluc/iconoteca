package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailArrowDown20: ImageVector
    get() {
        if (_MailArrowDown20 != null) {
            return _MailArrowDown20!!
        }
        _MailArrowDown20 = ImageVector.Builder(
            name = "MailArrowDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 11f)
                curveToRelative(1.33f, 0f, 2.55f, -0.47f, 3.5f, -1.26f)
                verticalLineToRelative(4.76f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(7.37f)
                lineToRelative(7.75f, 4.56f)
                curveToRelative(0.15f, 0.1f, 0.35f, 0.1f, 0.5f, 0f)
                lineToRelative(2.23f, -1.31f)
                curveToRelative(0.63f, 0.24f, 1.3f, 0.38f, 2.02f, 0.38f)
                close()
                moveToRelative(-10f, -7f)
                horizontalLineToRelative(4.7f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 2.24f, 6.07f)
                lineToRelative(-1.44f, 0.85f)
                lineToRelative(-7.98f, -4.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                close()
                moveToRelative(10f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-2.35f, -4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(14f, 6.29f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.14f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _MailArrowDown20!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowDown20: ImageVector? = null
