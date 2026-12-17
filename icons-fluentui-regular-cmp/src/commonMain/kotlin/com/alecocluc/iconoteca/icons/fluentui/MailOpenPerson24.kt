package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailOpenPerson24: ImageVector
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
                moveTo(12f, 3.62f)
                lineTo(3.9f, 8.43f)
                lineToRelative(8.1f, 4.22f)
                lineToRelative(8.23f, -4.22f)
                lineTo(12f, 3.62f)
                close()
                moveToRelative(-0.17f, 10.61f)
                arcToRelative(0.83f, 0.83f, 0f, false, true, -0.19f, -0.07f)
                lineTo(3.5f, 9.91f)
                verticalLineToRelative(6.84f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(8.06f)
                curveToRelative(-0.2f, 0.38f, -0.31f, 0.81f, -0.31f, 1.27f)
                verticalLineToRelative(0.1f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 0.13f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 16.75f)
                verticalLineTo(9.1f)
                curveToRelative(0f, -0.73f, 0.36f, -1.42f, 0.96f, -1.84f)
                lineToRelative(0.14f, -0.1f)
                lineToRelative(8.5f, -5.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.78f, 0f)
                lineToRelative(9f, 5.26f)
                curveToRelative(0.85f, 0.5f, 0.82f, 1.74f, -0.06f, 2.19f)
                lineTo(18.52f, 11f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.85f, 1.47f)
                lineToRelative(-3.3f, 1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.52f, 0.06f)
                close()
                moveToRelative(9.17f, 0.27f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(14f, 21.44f, 14f, 19.88f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.99f, 0.8f, -1.78f, 1.77f, -1.78f)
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
