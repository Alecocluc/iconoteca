package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonMail28: ImageVector
    get() {
        if (_PersonMail28 != null) {
            return _PersonMail28!!
        }
        _PersonMail28 = ImageVector.Builder(
            name = "PersonMail28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 25f)
                arcToRelative(3f, 3f, 0f, false, false, 0.17f, 1f)
                horizontalLineTo(13f)
                curveToRelative(-5.79f, 0f, -10f, -2.57f, -10f, -6.29f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(7.76f)
                curveToRelative(-0.37f, 0.41f, -0.62f, 0.93f, -0.72f, 1.5f)
                horizontalLineTo(6f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(0.85f)
                curveToRelative(0f, 2.68f, 3.39f, 4.79f, 8.5f, 4.79f)
                verticalLineToRelative(0.5f)
                close()
                moveToRelative(0f, -23f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(1f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(0.2f)
                lineToRelative(-6.5f, 3.24f)
                lineTo(14f, 18.7f)
                verticalLineToRelative(-0.19f)
                close()
                moveToRelative(6.72f, 4.45f)
                lineTo(27f, 19.8f)
                verticalLineToRelative(4.69f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-4.7f)
                lineToRelative(6.28f, 3.15f)
                curveToRelative(0.14f, 0.07f, 0.3f, 0.07f, 0.44f, 0f)
                close()
            }
        }.build()
        return _PersonMail28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonMail28: ImageVector? = null
