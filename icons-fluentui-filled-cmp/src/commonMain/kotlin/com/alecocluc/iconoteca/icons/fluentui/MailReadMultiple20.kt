package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailReadMultiple20: ImageVector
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
                moveTo(8.74f, 2.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.52f, 0f)
                lineToRelative(6.03f, 3.71f)
                lineToRelative(0.2f, 0.14f)
                lineToRelative(-6.49f, 4f)
                lineToRelative(-6.48f, -4f)
                curveToRelative(0.06f, -0.05f, 0.12f, -0.1f, 0.2f, -0.14f)
                lineToRelative(6.02f, -3.7f)
                close()
                moveToRelative(7.24f, 4.72f)
                lineToRelative(0.02f, 0.27f)
                verticalLineToRelative(5.44f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(7.06f)
                curveToRelative(0f, -0.1f, 0f, -0.18f, 0.02f, -0.27f)
                lineToRelative(6.72f, 4.14f)
                curveToRelative(0.16f, 0.1f, 0.36f, 0.1f, 0.52f, 0f)
                lineToRelative(6.72f, -4.14f)
                close()
                moveTo(4.5f, 16f)
                curveToRelative(0.46f, 0.6f, 1.18f, 1f, 2f, 1f)
                horizontalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(8.06f)
                curveToRelative(0f, -0.52f, -0.27f, -1f, -0.71f, -1.28f)
                lineToRelative(-0.34f, -0.2f)
                curveToRelative(0.03f, 0.15f, 0.05f, 0.32f, 0.05f, 0.48f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(4.5f)
                close()
            }
        }.build()
        return _MailReadMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _MailReadMultiple20: ImageVector? = null
