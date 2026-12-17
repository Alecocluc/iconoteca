package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForwardDownPerson20: ImageVector
    get() {
        if (_ArrowForwardDownPerson20 != null) {
            return _ArrowForwardDownPerson20!!
        }
        _ArrowForwardDownPerson20 = ImageVector.Builder(
            name = "ArrowForwardDownPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.61f, 4.32f)
                lineTo(16.3f, 7f)
                horizontalLineToRelative(-4.55f)
                curveTo(8.8f, 6.9f, 7f, 5.27f, 7f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.2f)
                curveTo(6.11f, 6.03f, 8.48f, 8f, 12f, 8f)
                horizontalLineToRelative(4.3f)
                lineToRelative(-2.69f, 2.68f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.77f, 0.64f)
                lineToRelative(3.55f, -3.55f)
                lineToRelative(0.05f, -0.07f)
                lineToRelative(0.04f, -0.08f)
                lineToRelative(0.02f, -0.06f)
                lineToRelative(0.02f, -0.09f)
                verticalLineToRelative(-0.06f)
                verticalLineToRelative(0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.01f, -0.1f)
                verticalLineToRelative(-0.03f)
                lineToRelative(-0.03f, -0.06f)
                lineToRelative(-0.03f, -0.06f)
                lineToRelative(-0.05f, -0.07f)
                lineToRelative(-3.56f, -3.57f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0.77f)
                close()
                moveTo(7.5f, 11f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(9f, 15.5f)
                curveTo(9f, 16.74f, 8f, 18f, 5.5f, 18f)
                reflectiveCurveTo(2f, 16.75f, 2f, 15.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _ArrowForwardDownPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForwardDownPerson20: ImageVector? = null
