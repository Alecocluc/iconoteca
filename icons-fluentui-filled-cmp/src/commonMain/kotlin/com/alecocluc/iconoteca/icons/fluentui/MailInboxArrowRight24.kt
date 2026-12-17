package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailInboxArrowRight24: ImageVector
    get() {
        if (_MailInboxArrowRight24 != null) {
            return _MailInboxArrowRight24!!
        }
        _MailInboxArrowRight24 = ImageVector.Builder(
            name = "MailInboxArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 4f)
                curveToRelative(-0.2f, 0.47f, -0.34f, 0.98f, -0.42f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(14f)
                horizontalLineTo(9f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 4.5f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(-1.73f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, 1.5f, -1.08f)
                verticalLineToRelative(7.56f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 18.75f)
                verticalLineTo(7.25f)
                curveTo(3f, 5.45f, 4.46f, 4f, 6.25f, 4f)
                horizontalLineToRelative(4.25f)
                close()
                moveToRelative(6f, -3f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0.22f, 2.59f)
                lineToRelative(-0.07f, 0.06f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.56f)
                lineToRelative(0.06f, 0.07f)
                lineTo(18.29f, 6f)
                horizontalLineToRelative(-5.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.41f)
                lineToRelative(-0.01f, 0.09f)
                verticalLineToRelative(0.09f)
                curveToRelative(0.05f, 0.2f, 0.2f, 0.36f, 0.41f, 0.4f)
                lineTo(13f, 7f)
                horizontalLineToRelative(5.3f)
                lineToRelative(-1.65f, 1.65f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(0.06f, -0.07f)
                lineToRelative(2.54f, -2.54f)
                lineToRelative(0.04f, -0.05f)
                lineToRelative(0.03f, -0.07f)
                lineToRelative(0.02f, -0.06f)
                lineToRelative(0.02f, -0.08f)
                verticalLineToRelative(-0.1f)
                lineToRelative(-0.02f, -0.08f)
                lineToRelative(-0.03f, -0.08f)
                lineToRelative(-0.04f, -0.07f)
                lineToRelative(-0.04f, -0.06f)
                lineToRelative(-2.52f, -2.51f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, 0f)
                close()
            }
        }.build()
        return _MailInboxArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxArrowRight24: ImageVector? = null
