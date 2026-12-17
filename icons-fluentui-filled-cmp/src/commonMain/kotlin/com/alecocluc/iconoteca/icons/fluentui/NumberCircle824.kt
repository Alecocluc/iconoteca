package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle824: ImageVector
    get() {
        if (_NumberCircle824 != null) {
            return _NumberCircle824!!
        }
        _NumberCircle824 = ImageVector.Builder(
            name = "NumberCircle824",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
                moveToRelative(0f, -14f)
                curveToRelative(-1.04f, 0f, -1.75f, 0.74f, -1.75f, 1.5f)
                reflectiveCurveTo(10.95f, 11f, 12f, 11f)
                curveToRelative(1.04f, 0f, 1.75f, -0.74f, 1.75f, -1.5f)
                reflectiveCurveTo(13.05f, 8f, 12f, 8f)
                close()
                moveToRelative(2.2f, 3.72f)
                curveToRelative(0.78f, 0.58f, 1.3f, 1.48f, 1.3f, 2.53f)
                curveToRelative(0f, 1.86f, -1.64f, 3.25f, -3.5f, 3.25f)
                reflectiveCurveToRelative(-3.5f, -1.39f, -3.5f, -3.25f)
                curveToRelative(0f, -1.05f, 0.52f, -1.95f, 1.3f, -2.53f)
                arcTo(2.87f, 2.87f, 0f, false, true, 8.76f, 9.5f)
                curveToRelative(0f, -1.73f, 1.53f, -3f, 3.25f, -3f)
                reflectiveCurveToRelative(3.25f, 1.27f, 3.25f, 3f)
                curveToRelative(0f, 0.9f, -0.42f, 1.68f, -1.06f, 2.22f)
                close()
                moveToRelative(-2.2f, 0.78f)
                curveToRelative(-1.17f, 0f, -2f, 0.85f, -2f, 1.75f)
                reflectiveCurveTo(10.83f, 16f, 12f, 16f)
                reflectiveCurveToRelative(2f, -0.85f, 2f, -1.75f)
                reflectiveCurveToRelative(-0.83f, -1.75f, -2f, -1.75f)
                close()
            }
        }.build()
        return _NumberCircle824!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle824: ImageVector? = null
