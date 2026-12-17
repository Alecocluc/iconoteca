package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForwardDownPerson20: ImageVector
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
                moveTo(13.43f, 4.74f)
                lineTo(15.7f, 7f)
                horizontalLineToRelative(-3.95f)
                curveToRelative(-2.8f, -0.1f, -4.49f, -1.62f, -4.49f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.21f)
                curveTo(5.87f, 6.42f, 8.35f, 8.5f, 12f, 8.5f)
                horizontalLineToRelative(3.69f)
                lineToRelative(-2.26f, 2.26f)
                lineToRelative(-0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.13f, 0.98f)
                lineToRelative(3.54f, -3.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.09f, -0.1f)
                lineToRelative(0.03f, -0.06f)
                lineToRelative(0.05f, -0.1f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(0.02f, -0.1f)
                verticalLineTo(7.68f)
                lineToRelative(-0.01f, -0.06f)
                lineToRelative(-0.02f, -0.07f)
                lineToRelative(-0.03f, -0.09f)
                lineToRelative(-0.05f, -0.1f)
                lineToRelative(-0.04f, -0.05f)
                lineToRelative(-0.07f, -0.08f)
                lineToRelative(-3.54f, -3.54f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.13f)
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
