package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeGarage20: ImageVector
    get() {
        if (_HomeGarage20 != null) {
            return _HomeGarage20!!
        }
        _HomeGarage20 = ImageVector.Builder(
            name = "HomeGarage20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.67f, 3.13f)
                lineToRelative(-5.5f, 4.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, 0.37f)
                verticalLineToRelative(7.04f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, -0.37f)
                lineToRelative(-5.5f, -4.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                close()
                moveTo(4.5f, 17f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.46f)
                curveToRelative(0f, -0.43f, 0.18f, -0.83f, 0.5f, -1.11f)
                lineTo(9f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.5f, 4.96f)
                curveToRelative(0.32f, 0.28f, 0.5f, 0.68f, 0.5f, 1.1f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(8.5f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(0f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _HomeGarage20!!
    }

@Suppress("ObjectPropertyName")
private var _HomeGarage20: ImageVector? = null
