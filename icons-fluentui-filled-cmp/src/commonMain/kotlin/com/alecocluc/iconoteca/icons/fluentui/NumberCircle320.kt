package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle320: ImageVector
    get() {
        if (_NumberCircle320 != null) {
            return _NumberCircle320!!
        }
        _NumberCircle320 = ImageVector.Builder(
            name = "NumberCircle320",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-1f, 8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(1.02f, 0f, 1.75f, -0.73f, 1.75f, -1.5f)
                reflectiveCurveTo(11.02f, 6.5f, 10f, 6.5f)
                arcToRelative(2.53f, 2.53f, 0f, false, false, -1.87f, 0.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, -0.64f)
                verticalLineToRelative(-0.01f)
                lineToRelative(0.02f, -0.01f)
                arcToRelative(2f, 2f, 0f, false, true, 0.17f, -0.18f)
                arcTo(3.53f, 3.53f, 0f, false, true, 10f, 5.5f)
                curveToRelative(1.46f, 0f, 2.75f, 1.07f, 2.75f, 2.5f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, -1.1f, 2f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 1.1f, 2f)
                curveToRelative(0f, 1.43f, -1.29f, 2.5f, -2.75f, 2.5f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, -2.61f, -1.16f)
                lineToRelative(-0.02f, -0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, -0.65f)
                lineToRelative(0.02f, 0.02f)
                lineToRelative(0.1f, 0.09f)
                arcToRelative(2.53f, 2.53f, 0f, false, false, 1.76f, 0.71f)
                curveToRelative(1.01f, 0f, 1.74f, -0.73f, 1.74f, -1.5f)
                reflectiveCurveToRelative(-0.73f, -1.5f, -1.75f, -1.5f)
                horizontalLineToRelative(-0.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 10f)
                close()
            }
        }.build()
        return _NumberCircle320!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle320: ImageVector? = null
