package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTrending20: ImageVector
    get() {
        if (_ArrowTrending20 != null) {
            return _ArrowTrending20!!
        }
        _ArrowTrending20 = ImageVector.Builder(
            name = "ArrowTrending20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.94f, 5.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.7f, -0.46f)
                horizontalLineToRelative(-5.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.69f)
                lineToRelative(-4.94f, 4.94f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-5.25f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(8f, 11.06f)
                lineToRelative(1.97f, 1.97f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.47f, -5.47f)
                verticalLineToRelative(3.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.1f, -0.02f, -0.2f, -0.06f, -0.29f)
                close()
            }
        }.build()
        return _ArrowTrending20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrending20: ImageVector? = null
