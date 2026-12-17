package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailReadMultiple16: ImageVector
    get() {
        if (_MailReadMultiple16 != null) {
            return _MailReadMultiple16!!
        }
        _MailReadMultiple16 = ImageVector.Builder(
            name = "MailReadMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.24f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.48f, 0f)
                lineTo(1.7f, 3.82f)
                curveTo(1.27f, 4.06f, 1f, 4.51f, 1f, 5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.5f, -0.27f, -0.94f, -0.7f, -1.18f)
                lineTo(7.24f, 1.06f)
                close()
                moveTo(2.18f, 4.7f)
                lineTo(7f, 2.07f)
                lineToRelative(4.82f, 2.63f)
                lineToRelative(0.08f, 0.06f)
                lineTo(7f, 7.43f)
                lineTo(2.1f, 4.76f)
                arcToRelative(0.34f, 0.34f, 0f, false, true, 0.08f, -0.06f)
                close()
                moveToRelative(5.06f, 3.74f)
                lineTo(12f, 5.84f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5.84f)
                lineToRelative(4.76f, 2.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
                moveTo(3.27f, 13f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(3.27f)
                close()
            }
        }.build()
        return _MailReadMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _MailReadMultiple16: ImageVector? = null
