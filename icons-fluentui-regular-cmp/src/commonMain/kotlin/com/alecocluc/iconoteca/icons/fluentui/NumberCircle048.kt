package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle048: ImageVector
    get() {
        if (_NumberCircle048 != null) {
            return _NumberCircle048!!
        }
        _NumberCircle048 = ImageVector.Builder(
            name = "NumberCircle048",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, -35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, 35f, 0f)
                close()
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
                moveToRelative(-5f, -20f)
                curveToRelative(0f, -2.61f, 0.39f, -4.8f, 1.21f, -6.29f)
                arcTo(3.99f, 3.99f, 0f, false, true, 24f, 15.5f)
                curveToRelative(1.86f, 0f, 3.02f, 0.82f, 3.79f, 2.21f)
                curveTo(28.6f, 19.21f, 29f, 21.4f, 29f, 24f)
                reflectiveCurveToRelative(-0.39f, 4.8f, -1.21f, 6.29f)
                arcTo(3.99f, 3.99f, 0f, false, true, 24f, 32.5f)
                arcToRelative(3.99f, 3.99f, 0f, false, true, -3.79f, -2.21f)
                curveTo(19.4f, 28.79f, 19f, 26.6f, 19f, 24f)
                close()
                moveToRelative(5f, -11f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -5.98f, 3.5f)
                curveToRelative(-1.12f, 2.04f, -1.52f, 4.73f, -1.52f, 7.5f)
                curveToRelative(0f, 2.77f, 0.4f, 5.46f, 1.52f, 7.5f)
                arcTo(6.47f, 6.47f, 0f, false, false, 24f, 35f)
                curveToRelative(2.83f, 0f, 4.8f, -1.37f, 5.98f, -3.5f)
                curveToRelative(1.12f, -2.04f, 1.52f, -4.73f, 1.52f, -7.5f)
                curveToRelative(0f, -2.77f, -0.4f, -5.46f, -1.52f, -7.5f)
                arcTo(6.47f, 6.47f, 0f, false, false, 24f, 13f)
                close()
            }
        }.build()
        return _NumberCircle048!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle048: ImageVector? = null
