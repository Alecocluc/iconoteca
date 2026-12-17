package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownLeft20: ImageVector
    get() {
        if (_ArrowDownLeft20 != null) {
            return _ArrowDownLeft20!!
        }
        _ArrowDownLeft20 = ImageVector.Builder(
            name = "ArrowDownLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 16.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                verticalLineToRelative(5.69f)
                lineTo(15.72f, 3.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(5.56f, 15.5f)
                horizontalLineToRelative(5.7f)
                curveToRelative(0.4f, 0f, 0.74f, 0.34f, 0.74f, 0.75f)
                close()
            }
        }.build()
        return _ArrowDownLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft20: ImageVector? = null
