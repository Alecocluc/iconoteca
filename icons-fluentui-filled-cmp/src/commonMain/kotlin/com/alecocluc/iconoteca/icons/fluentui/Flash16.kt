package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Flash16: ImageVector
    get() {
        if (_Flash16 != null) {
            return _Flash16!!
        }
        _Flash16 = ImageVector.Builder(
            name = "Flash16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.87f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.96f, 0.71f)
                lineTo(3.03f, 8.04f)
                curveToRelative(-0.14f, 0.48f, 0.22f, 0.96f, 0.72f, 0.96f)
                horizontalLineToRelative(1.58f)
                lineToRelative(-1.28f, 4.39f)
                curveToRelative(-0.38f, 1.31f, 1.33f, 2.2f, 2.18f, 1.13f)
                lineToRelative(6.6f, -8.3f)
                arcTo(0.75f, 0.75f, 0f, false, false, 12.26f, 5f)
                horizontalLineToRelative(-2.03f)
                lineToRelative(1f, -2.65f)
                arcTo(1f, 1f, 0f, false, false, 10.27f, 1f)
                horizontalLineToRelative(-4.4f)
                close()
            }
        }.build()
        return _Flash16!!
    }

@Suppress("ObjectPropertyName")
private var _Flash16: ImageVector? = null
