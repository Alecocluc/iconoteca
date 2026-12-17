package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailOpenPerson20: ImageVector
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
                moveTo(9.74f, 2.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.52f, 0f)
                lineToRelative(6.77f, 4.06f)
                arcToRelative(2f, 2f, 0f, false, true, 0.7f, 0.71f)
                lineTo(10f, 10.94f)
                lineToRelative(-7.73f, -4.1f)
                arcToRelative(2f, 2f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(6.77f, -4.07f)
                close()
                moveToRelative(3.14f, 8.47f)
                lineToRelative(-2.65f, 1.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0f)
                lineTo(2f, 7.83f)
                verticalLineToRelative(5.67f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 16f)
                horizontalLineToRelative(6.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.22f, -1.99f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.4f, -3.47f)
                close()
                moveTo(17.5f, 12f)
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
