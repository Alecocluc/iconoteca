package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeEmpty20: ImageVector
    get() {
        if (_HomeEmpty20 != null) {
            return _HomeEmpty20!!
        }
        _HomeEmpty20 = ImageVector.Builder(
            name = "HomeEmpty20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.5f, 4.95f)
                curveToRelative(0.32f, 0.28f, 0.5f, 0.68f, 0.5f, 1.11f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.45f)
                curveToRelative(0f, -0.43f, 0.18f, -0.83f, 0.5f, -1.11f)
                lineTo(9f, 2.39f)
                close()
                moveToRelative(1.33f, 0.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                lineToRelative(-5.5f, 4.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, 0.37f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, -0.37f)
                lineToRelative(-5.5f, -4.95f)
                close()
            }
        }.build()
        return _HomeEmpty20!!
    }

@Suppress("ObjectPropertyName")
private var _HomeEmpty20: ImageVector? = null
