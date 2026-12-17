package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailInboxArrowUp24: ImageVector
    get() {
        if (_MailInboxArrowUp24 != null) {
            return _MailInboxArrowUp24!!
        }
        _MailInboxArrowUp24 = ImageVector.Builder(
            name = "MailInboxArrowUp24",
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
                moveToRelative(0.13f, 2.02f)
                lineTo(16.54f, 3f)
                horizontalLineToRelative(-0.11f)
                lineToRelative(-0.06f, 0.02f)
                lineToRelative(-0.08f, 0.03f)
                lineToRelative(-0.07f, 0.04f)
                lineToRelative(-0.06f, 0.04f)
                lineToRelative(-2.51f, 2.52f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.56f)
                lineToRelative(0.06f, 0.07f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.12f, 0.4f, 0.12f, 0.56f, 0f)
                lineToRelative(0.07f, -0.06f)
                lineTo(16f, 4.71f)
                verticalLineToRelative(5.38f)
                curveToRelative(0.05f, 0.2f, 0.2f, 0.36f, 0.41f, 0.4f)
                lineToRelative(0.09f, 0.01f)
                horizontalLineToRelative(0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.41f)
                lineTo(17f, 10f)
                verticalLineTo(4.7f)
                lineToRelative(1.65f, 1.65f)
                lineToRelative(0.07f, 0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-2.54f, -2.55f)
                lineToRelative(-0.05f, -0.03f)
                lineToRelative(-0.07f, -0.03f)
                lineToRelative(-0.06f, -0.02f)
                close()
            }
        }.build()
        return _MailInboxArrowUp24!!
    }

@Suppress("ObjectPropertyName")
private var _MailInboxArrowUp24: ImageVector? = null
