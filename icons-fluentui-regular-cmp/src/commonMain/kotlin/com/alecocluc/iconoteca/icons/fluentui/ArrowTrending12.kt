package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowTrending12: ImageVector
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
                moveTo(10.96f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, -0.3f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineTo(6f, 6.3f)
                lineTo(4.85f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(4.5f, 6.21f)
                lineToRelative(1.15f, 1.14f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineTo(10f, 3.71f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.04f, -0.2f)
                close()
            }
        }.build()
        return _ArrowTrending12!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrending12: ImageVector? = null
