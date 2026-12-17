package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailReadMultiple16: ImageVector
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
                curveToRelative(-0.2f, 0.11f, -0.37f, 0.27f, -0.49f, 0.45f)
                lineTo(7f, 7.43f)
                lineToRelative(5.79f, -3.16f)
                arcToRelative(1.34f, 1.34f, 0f, false, false, -0.49f, -0.45f)
                lineTo(7.24f, 1.06f)
                close()
                moveTo(1f, 10f)
                verticalLineTo(5.3f)
                lineToRelative(5.76f, 3.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                lineTo(13f, 5.3f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(2.27f, 3f)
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
