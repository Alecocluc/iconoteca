package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle316: ImageVector
    get() {
        if (_NumberCircle316 != null) {
            return _NumberCircle316!!
        }
        _NumberCircle316 = ImageVector.Builder(
            name = "NumberCircle316",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(6f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveTo(6.7f, 6f)
                lineToRelative(-0.07f, 0.08f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.75f, -0.66f)
                curveToRelative(0.04f, -0.05f, 0.08f, -0.1f, 0.16f, -0.16f)
                arcTo(3.03f, 3.03f, 0f, false, true, 8f, 4.5f)
                curveToRelative(1.17f, 0f, 2.25f, 0.83f, 2.25f, 2f)
                curveToRelative(0f, 0.62f, -0.3f, 1.14f, -0.76f, 1.5f)
                curveToRelative(0.46f, 0.36f, 0.76f, 0.88f, 0.76f, 1.5f)
                curveToRelative(0f, 1.17f, -1.08f, 2f, -2.25f, 2f)
                arcToRelative(2.92f, 2.92f, 0f, false, true, -2.12f, -0.92f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.75f, -0.66f)
                lineToRelative(0.07f, 0.07f)
                arcToRelative(2.02f, 2.02f, 0f, false, false, 1.3f, 0.51f)
                curveToRelative(0.77f, 0f, 1.25f, -0.52f, 1.25f, -1f)
                reflectiveCurveToRelative(-0.48f, -1f, -1.25f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(8f)
                curveToRelative(0.77f, 0f, 1.25f, -0.52f, 1.25f, -1f)
                reflectiveCurveToRelative(-0.48f, -1f, -1.25f, -1f)
                arcToRelative(1.92f, 1.92f, 0f, false, false, -1.3f, 0.5f)
                close()
            }
        }.build()
        return _NumberCircle316!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle316: ImageVector? = null
