package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailReadMultiple20: ImageVector
    get() {
        if (_MailReadMultiple20 != null) {
            return _MailReadMultiple20!!
        }
        _MailReadMultiple20 = ImageVector.Builder(
            name = "MailReadMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.26f, 2.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.52f, 0f)
                lineTo(2.7f, 5.78f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 7.06f)
                verticalLineToRelative(5.44f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(7.06f)
                curveToRelative(0f, -0.52f, -0.27f, -1f, -0.71f, -1.28f)
                lineToRelative(-6.03f, -3.7f)
                close()
                moveTo(3.46f, 6.5f)
                lineTo(9f, 3.09f)
                lineToRelative(5.55f, 3.41f)
                lineTo(9f, 9.91f)
                lineTo(3.45f, 6.5f)
                close()
                moveTo(3f, 7.4f)
                lineToRelative(5.74f, 3.53f)
                curveToRelative(0.16f, 0.1f, 0.36f, 0.1f, 0.52f, 0f)
                lineTo(15f, 7.39f)
                verticalLineToRelative(5.11f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 12.5f)
                verticalLineTo(7.4f)
                close()
                moveTo(6.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(7.06f)
                curveToRelative(0f, -0.16f, -0.02f, -0.33f, -0.05f, -0.48f)
                lineToRelative(0.34f, 0.2f)
                curveToRelative(0.44f, 0.27f, 0.71f, 0.76f, 0.71f, 1.28f)
                verticalLineTo(13f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(6.5f)
                close()
            }
        }.build()
        return _MailReadMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _MailReadMultiple20: ImageVector? = null
