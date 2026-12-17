package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailInboxCheckmark24: ImageVector
    get() {
        if (_MailInboxCheckmark24 != null) {
            return _MailInboxCheckmark24!!
        }
        _MailInboxCheckmark24 = ImageVector.Builder(
            name = "MailInboxCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(15.5f, 7.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-0.35f, 8.12f)
                verticalLineTo(14f)
                horizontalLineTo(15f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                verticalLineToRelative(-0.1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9f, 14f)
                horizontalLineTo(4.5f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.83f)
                curveToRelative(0.08f, -0.52f, 0.22f, -1.03f, 0.42f, -1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 7.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 20.55f, 4.46f, 22f, 6.25f, 22f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-7.56f)
                curveToRelative(-0.44f, 0.43f, -0.95f, 0.8f, -1.5f, 1.08f)
                close()
            }
        }.build()
        return _MailInboxCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxCheckmark24: ImageVector? = null
