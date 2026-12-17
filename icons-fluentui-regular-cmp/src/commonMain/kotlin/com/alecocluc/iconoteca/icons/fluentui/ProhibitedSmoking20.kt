package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProhibitedSmoking20: ImageVector
    get() {
        if (_ProhibitedSmoking20 != null) {
            return _ProhibitedSmoking20!!
        }
        _ProhibitedSmoking20 = ImageVector.Builder(
            name = "ProhibitedSmoking20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(0.7f, 8f)
                horizontalLineToRelative(3.8f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(8.7f)
                lineToRelative(-3.28f, 3.3f)
                arcToRelative(7f, 7f, 0f, false, false, 9.87f, -9.87f)
                lineToRelative(-4.58f, 4.57f)
                close()
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, false, false, -5.3f, 11.58f)
                lineTo(7.3f, 12f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.3f)
                lineToRelative(5.28f, -5.3f)
                arcTo(6.97f, 6.97f, 0f, false, false, 10f, 3f)
                close()
                moveToRelative(-4f, 9f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -6.36f)
                curveToRelative(0f, -0.16f, 0.21f, -0.21f, 0.28f, -0.07f)
                lineToRelative(0.4f, 0.79f)
                arcToRelative(1f, 1f, 0f, false, true, -0.19f, 1.15f)
                lineToRelative(-0.2f, 0.2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.29f, 0.7f)
                verticalLineToRelative(1.03f)
                curveToRelative(0f, 0.26f, -0.36f, 0.35f, -0.47f, 0.11f)
                lineToRelative(-0.41f, -0.81f)
                curveToRelative(-0.35f, -0.71f, -0.13f, -1.57f, 0.53f, -2f)
                arcTo(0.78f, 0.78f, 0f, false, false, 6f, 6.07f)
                verticalLineToRelative(-0.44f)
                close()
            }
        }.build()
        return _ProhibitedSmoking20!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedSmoking20: ImageVector? = null
