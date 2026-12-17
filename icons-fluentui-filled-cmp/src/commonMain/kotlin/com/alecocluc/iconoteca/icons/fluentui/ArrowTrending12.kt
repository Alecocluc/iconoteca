package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTrending12: ImageVector
    get() {
        if (_ArrowTrending12 != null) {
            return _ArrowTrending12!!
        }
        _ArrowTrending12 = ImageVector.Builder(
            name = "ArrowTrending12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.32f)
                lineToRelative(-2.6f, 2.9f)
                lineToRelative(-0.94f, -0.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(1.22f, 7.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineTo(4.5f, 6.56f)
                lineToRelative(0.97f, 0.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.09f, -0.03f)
                lineTo(9.5f, 4.21f)
                verticalLineToRelative(2.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _ArrowTrending12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrending12: ImageVector? = null
