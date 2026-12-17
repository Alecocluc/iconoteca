package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MailBriefcase48: ImageVector
    get() {
        if (_MailBriefcase48 != null) {
            return _MailBriefcase48!!
        }
        _MailBriefcase48 = ImageVector.Builder(
            name = "MailBriefcase48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 37.5f, 2f)
                horizontalLineToRelative(-5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 29f, 5.5f)
                close()
                moveTo(32.5f, 4f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-8f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveTo(10.25f, 9f)
                horizontalLineTo(22.1f)
                curveToRelative(-0.07f, 0.32f, -0.1f, 0.66f, -0.1f, 1f)
                verticalLineToRelative(11f)
                arcToRelative(5f, 5f, 0f, false, false, 2.29f, 4.2f)
                lineToRelative(-0.29f, 0.15f)
                lineToRelative(-19.98f, -10.6f)
                arcTo(6.25f, 6.25f, 0f, false, true, 10.25f, 9f)
                close()
                moveToRelative(14.33f, 18.87f)
                lineTo(28.13f, 26f)
                horizontalLineTo(43f)
                curveToRelative(0.34f, 0f, 0.68f, -0.03f, 1f, -0.1f)
                verticalLineToRelative(8.85f)
                curveTo(44f, 38.2f, 41.2f, 41f, 37.75f, 41f)
                horizontalLineToRelative(-27.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 34.75f)
                verticalLineTo(17.57f)
                lineToRelative(19.41f, 10.3f)
                curveToRelative(0.37f, 0.2f, 0.8f, 0.2f, 1.17f, 0f)
                close()
            }
        }.build()
        return _MailBriefcase48!!
    }

@Suppress("ObjectPropertyName")
private var _MailBriefcase48: ImageVector? = null
