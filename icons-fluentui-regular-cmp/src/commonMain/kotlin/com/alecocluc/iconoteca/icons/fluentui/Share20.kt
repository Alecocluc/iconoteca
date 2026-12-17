package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Share20: ImageVector
    get() {
        if (_Share20 != null) {
            return _Share20!!
        }
        _Share20 = ImageVector.Builder(
            name = "Share20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(3.8f, -0.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.53f, 0.09f)
                lineToRelative(5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.74f)
                lineToRelative(-5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.83f, -0.37f)
                verticalLineTo(9.34f)
                curveToRelative(-1.4f, 0.13f, -2.67f, 0.78f, -3.7f, 1.6f)
                arcToRelative(9.55f, 9.55f, 0f, false, false, -2.2f, 2.5f)
                lineToRelative(-0.15f, 0.28f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 13.5f)
                curveToRelative(0f, -2.05f, 0.38f, -4.28f, 1.52f, -6.02f)
                arcTo(6.57f, 6.57f, 0f, false, true, 13f, 4.5f)
                verticalLineTo(2.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.3f, -0.39f)
                close()
                moveTo(14f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                curveToRelative(-2.59f, 0f, -4.18f, 1.05f, -5.14f, 2.52f)
                arcToRelative(8.79f, 8.79f, 0f, false, false, -1.25f, 3.69f)
                arcToRelative(11f, 11f, 0f, false, true, 1.56f, -1.54f)
                arcToRelative(7.8f, 7.8f, 0f, false, true, 4.83f, -1.85f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.56f)
                lineTo(17.75f, 7f)
                lineTo(14f, 3.62f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _Share20!!
    }

@Suppress("ObjectPropertyName")
private var _Share20: ImageVector? = null
