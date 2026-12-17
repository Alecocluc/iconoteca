package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailOpenPerson20: ImageVector
    get() {
        if (_MailOpenPerson20 != null) {
            return _MailOpenPerson20!!
        }
        _MailOpenPerson20 = ImageVector.Builder(
            name = "MailOpenPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3.08f)
                lineTo(3.49f, 7f)
                lineTo(3.47f, 7f)
                lineTo(10f, 10.92f)
                lineTo(16.53f, 7f)
                lineTo(10f, 3.08f)
                close()
                moveTo(9.98f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.24f, -0.07f)
                lineTo(3f, 7.88f)
                verticalLineToRelative(5.62f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(-0.22f, 0.3f, -0.38f, 0.63f, -0.45f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 13.5f)
                verticalLineTo(7.85f)
                arcToRelative(2f, 2f, 0f, false, true, 0.97f, -1.72f)
                lineToRelative(6.76f, -4.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.53f, 0f)
                lineToRelative(6.93f, 4.15f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0f, 1.54f)
                lineToRelative(-2.1f, 1.26f)
                arcToRelative(3f, 3f, 0f, false, false, -2.02f, 1.21f)
                lineToRelative(-2.81f, 1.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.28f, 0.07f)
                close()
                moveToRelative(7.52f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 17.75f, 12f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _MailOpenPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _MailOpenPerson20: ImageVector? = null
