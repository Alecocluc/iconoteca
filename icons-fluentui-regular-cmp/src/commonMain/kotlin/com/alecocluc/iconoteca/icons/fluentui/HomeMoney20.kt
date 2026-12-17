package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeMoney20: ImageVector
    get() {
        if (_HomeMoney20 != null) {
            return _HomeMoney20!!
        }
        _HomeMoney20 = ImageVector.Builder(
            name = "HomeMoney20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 12f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 16.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(6f)
                close()
                moveTo(9f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.5f, 4.94f)
                curveToRelative(0.32f, 0.29f, 0.5f, 0.7f, 0.5f, 1.12f)
                verticalLineToRelative(2.6f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -0.5f, -0.05f)
                horizontalLineTo(16f)
                verticalLineTo(8.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, -0.37f)
                lineToRelative(-5.5f, -4.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, 0f)
                lineToRelative(-5.5f, 4.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, 0.37f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.17f, 0.02f, 0.34f, 0.05f, 0.5f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.45f)
                curveToRelative(0f, -0.42f, 0.18f, -0.83f, 0.5f, -1.12f)
                lineTo(9f, 2.4f)
                close()
                moveToRelative(1f, 14.11f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(7f, -1f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-3.5f, -2f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-3f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _HomeMoney20!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMoney20: ImageVector? = null
