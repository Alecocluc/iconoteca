package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailArrowDoubleBack32: ImageVector
    get() {
        if (_MailArrowDoubleBack32 != null) {
            return _MailArrowDoubleBack32!!
        }
        _MailArrowDoubleBack32 = ImageVector.Builder(
            name = "MailArrowDoubleBack32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 16f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveTo(20.22f, 5.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-1.97f, 1.97f)
                lineToRelative(1.97f, 1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                close()
                moveToRelative(5.06f, 0f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(24.06f, 7.5f)
                horizontalLineToRelative(2.19f)
                arcTo(2.75f, 2.75f, 0f, false, true, 29f, 10.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-2.19f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(14.5f, 8.5f)
                arcToRelative(8.99f, 8.99f, 0f, false, false, 3.63f, 7.22f)
                lineTo(16f, 16.86f)
                lineTo(3.48f, 10.12f)
                lineTo(2f, 9.3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(8.7f)
                arcToRelative(8.97f, 8.97f, 0f, false, false, -0.7f, 3.5f)
                close()
                moveToRelative(1.97f, 10.38f)
                lineToRelative(3.73f, -2f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, 9.8f, -2.15f)
                verticalLineToRelative(7.77f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineTo(11.59f)
                lineToRelative(0.51f, 0.28f)
                lineToRelative(13.02f, 7.01f)
                arcToRelative(1f, 1f, 0f, false, false, 0.94f, 0f)
                close()
            }
        }.build()
        return _MailArrowDoubleBack32!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowDoubleBack32: ImageVector? = null
