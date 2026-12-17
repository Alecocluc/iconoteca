package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle832: ImageVector
    get() {
        if (_NumberCircle832 != null) {
            return _NumberCircle832!!
        }
        _NumberCircle832 = ImageVector.Builder(
            name = "NumberCircle832",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveToRelative(14f, -6f)
                curveToRelative(1.45f, 0f, 2.5f, 1.08f, 2.5f, 2.25f)
                reflectiveCurveTo(17.45f, 14.5f, 16f, 14.5f)
                reflectiveCurveToRelative(-2.5f, -1.08f, -2.5f, -2.25f)
                reflectiveCurveTo(14.55f, 10f, 16f, 10f)
                close()
                moveToRelative(2.98f, 5.44f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 1.52f, -3.19f)
                curveTo(20.5f, 9.83f, 18.41f, 8f, 16f, 8f)
                reflectiveCurveToRelative(-4.5f, 1.83f, -4.5f, 4.25f)
                curveToRelative(0f, 1.3f, 0.6f, 2.42f, 1.52f, 3.19f)
                arcTo(4.65f, 4.65f, 0f, false, false, 11f, 19.25f)
                curveToRelative(0f, 2.68f, 2.3f, 4.75f, 5f, 4.75f)
                reflectiveCurveToRelative(5f, -2.07f, 5f, -4.75f)
                curveToRelative(0f, -1.59f, -0.8f, -2.96f, -2.02f, -3.81f)
                close()
                moveTo(16f, 16.5f)
                curveToRelative(1.72f, 0f, 3f, 1.3f, 3f, 2.75f)
                curveToRelative(0f, 1.46f, -1.28f, 2.75f, -3f, 2.75f)
                reflectiveCurveToRelative(-3f, -1.3f, -3f, -2.75f)
                curveToRelative(0f, -1.46f, 1.28f, -2.75f, 3f, -2.75f)
                close()
            }
        }.build()
        return _NumberCircle832!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle832: ImageVector? = null
