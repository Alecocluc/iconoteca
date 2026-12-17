package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailOpenPerson24: ImageVector
    get() {
        if (_MailOpenPerson24 != null) {
            return _MailOpenPerson24!!
        }
        _MailOpenPerson24 = ImageVector.Builder(
            name = "MailOpenPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.65f, 14.16f)
                lineTo(2f, 9.13f)
                verticalLineToRelative(7.8f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5.26f, 20f)
                horizontalLineTo(13f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -0.13f)
                verticalLineToRelative(-0.1f)
                arcTo(2.77f, 2.77f, 0f, false, true, 15.77f, 17f)
                horizontalLineToRelative(0.28f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, -0.37f, -4.57f)
                lineToRelative(-3.33f, 1.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0f)
                close()
                moveToRelative(-0.03f, -12.05f)
                lineTo(3.1f, 7.17f)
                lineToRelative(-0.17f, 0.11f)
                curveToRelative(-0.16f, 0.12f, -0.31f, 0.26f, -0.43f, 0.41f)
                lineToRelative(9.5f, 4.96f)
                lineToRelative(9.5f, -4.96f)
                curveToRelative(-0.16f, -0.2f, -0.36f, -0.38f, -0.6f, -0.52f)
                lineTo(12.38f, 2.1f)
                lineToRelative(-0.1f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.66f, 0.06f)
                close()
                moveTo(21f, 14.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(14f, 21.44f, 14f, 19.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _MailOpenPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _MailOpenPerson24: ImageVector? = null
