package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowTrending16: ImageVector
    get() {
        if (_ArrowTrending16 != null) {
            return _ArrowTrending16!!
        }
        _ArrowTrending16 = ImageVector.Builder(
            name = "ArrowTrending16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 4f)
                horizontalLineToRelative(4.55f)
                lineToRelative(0.1f, 0.02f)
                lineToRelative(0.12f, 0.03f)
                lineToRelative(0.1f, 0.05f)
                lineToRelative(0.04f, 0.02f)
                lineToRelative(0.05f, 0.03f)
                lineToRelative(0.07f, 0.07f)
                lineToRelative(0.09f, 0.1f)
                lineToRelative(0.06f, 0.1f)
                lineToRelative(0.04f, 0.1f)
                lineToRelative(0.02f, 0.1f)
                lineToRelative(0.01f, 0.13f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(6.57f)
                lineToRelative(-4.22f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.08f)
                lineToRelative(-0.08f, -0.08f)
                lineToRelative(-1.47f, -1.47f)
                lineToRelative(-2.47f, 2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(3f, -3f)
                curveToRelative(0.26f, -0.27f, 0.68f, -0.3f, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(1.47f, 1.47f)
                lineToRelative(3.7f, -3.69f)
                horizontalLineToRelative(-2.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineTo(8f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ArrowTrending16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTrending16: ImageVector? = null
