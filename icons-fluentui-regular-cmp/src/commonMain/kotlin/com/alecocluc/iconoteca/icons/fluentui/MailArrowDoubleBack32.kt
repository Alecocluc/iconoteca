package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MailArrowDoubleBack32: ImageVector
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
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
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
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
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
                moveTo(6.5f, 5f)
                horizontalLineToRelative(8.7f)
                curveToRelative(-0.26f, 0.63f, -0.46f, 1.3f, -0.58f, 2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 9.5f)
                verticalLineToRelative(0.9f)
                lineToRelative(12f, 6.46f)
                lineToRelative(2.13f, -1.14f)
                curveToRelative(0.63f, 0.47f, 1.32f, 0.86f, 2.07f, 1.16f)
                lineToRelative(-3.73f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, 0f)
                lineTo(4f, 12.68f)
                verticalLineToRelative(9.82f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 25f)
                horizontalLineToRelative(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6.2f)
                arcToRelative(9.04f, 9.04f, 0f, false, false, 2f, -1.58f)
                verticalLineToRelative(7.78f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 22.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                close()
            }
        }.build()
        return _MailArrowDoubleBack32!!
    }

@Suppress("ObjectPropertyName")
private var _MailArrowDoubleBack32: ImageVector? = null
