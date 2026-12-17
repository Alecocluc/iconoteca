package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle848: ImageVector
    get() {
        if (_NumberCircle848 != null) {
            return _NumberCircle848!!
        }
        _NumberCircle848 = ImageVector.Builder(
            name = "NumberCircle848",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 0f, 35f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 0f, -35f)
                close()
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 40f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveToRelative(20f, -8.5f)
                curveToRelative(2f, 0f, 3.5f, 1.52f, 3.5f, 3.25f)
                reflectiveCurveTo(26f, 22f, 24f, 22f)
                reflectiveCurveToRelative(-3.5f, -1.52f, -3.5f, -3.25f)
                reflectiveCurveTo(22f, 15.5f, 24f, 15.5f)
                close()
                moveToRelative(3.91f, 7.61f)
                arcTo(5.62f, 5.62f, 0f, false, false, 30f, 18.75f)
                arcTo(5.88f, 5.88f, 0f, false, false, 24f, 13f)
                curveToRelative(-3.25f, 0f, -6f, 2.51f, -6f, 5.75f)
                curveToRelative(0f, 1.77f, 0.82f, 3.32f, 2.09f, 4.36f)
                arcTo(6.35f, 6.35f, 0f, false, false, 17f, 28.5f)
                curveToRelative(0f, 3.7f, 3.24f, 6.5f, 7f, 6.5f)
                reflectiveCurveToRelative(7f, -2.8f, 7f, -6.5f)
                arcToRelative(6.35f, 6.35f, 0f, false, false, -3.09f, -5.39f)
                close()
                moveTo(24f, 24.5f)
                curveToRelative(2.6f, 0f, 4.5f, 1.9f, 4.5f, 4f)
                reflectiveCurveToRelative(-1.9f, 4f, -4.5f, 4f)
                reflectiveCurveToRelative(-4.5f, -1.9f, -4.5f, -4f)
                reflectiveCurveToRelative(1.9f, -4f, 4.5f, -4f)
                close()
            }
        }.build()
        return _NumberCircle848!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle848: ImageVector? = null
