package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailArrowDoubleBack24: ImageVector
    get() {
        if (_MailArrowDoubleBack24 != null) {
            return _MailArrowDoubleBack24!!
        }
        _MailArrowDoubleBack24 = ImageVector.Builder(
            name = "MailArrowDoubleBack24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(-1.65f, -7.15f)
                lineTo(14.21f, 6.5f)
                lineToRelative(1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
                moveToRelative(3f, -0.7f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(17.71f, 6f)
                horizontalLineTo(20f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 20f, 7f)
                horizontalLineToRelative(-2.3f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2f, -2f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(17.5f, 13f)
                curveToRelative(1.75f, 0f, 3.33f, -0.69f, 4.5f, -1.81f)
                verticalLineToRelative(5.56f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(2f, 16.75f)
                verticalLineTo(8.61f)
                lineToRelative(9.65f, 5.05f)
                curveToRelative(0.22f, 0.12f, 0.48f, 0.12f, 0.7f, 0f)
                lineToRelative(2.41f, -1.26f)
                curveToRelative(0.84f, 0.38f, 1.76f, 0.6f, 2.74f, 0.6f)
                close()
                moveTo(5.25f, 4f)
                horizontalLineToRelative(6.25f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, 1.8f, 7.47f)
                lineToRelative(-1.3f, 0.68f)
                lineToRelative(-9.98f, -5.23f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.04f, -2.91f)
                lineTo(5.25f, 4f)
                close()
            }
        }.build()
        return _MailArrowDoubleBack24!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowDoubleBack24: ImageVector? = null
