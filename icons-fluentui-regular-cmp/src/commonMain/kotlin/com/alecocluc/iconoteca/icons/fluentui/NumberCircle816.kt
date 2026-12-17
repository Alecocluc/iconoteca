package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle816: ImageVector
    get() {
        if (_NumberCircle816 != null) {
            return _NumberCircle816!!
        }
        _NumberCircle816 = ImageVector.Builder(
            name = "NumberCircle816",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcTo(7f, 7f, 0f, false, true, 1f, 8f)
                close()
                moveToRelative(7f, -2.5f)
                curveToRelative(0.6f, 0f, 1f, 0.43f, 1f, 0.88f)
                curveToRelative(0f, 0.44f, -0.4f, 0.87f, -1f, 0.87f)
                reflectiveCurveToRelative(-1f, -0.43f, -1f, -0.88f)
                curveToRelative(0f, -0.44f, 0.4f, -0.87f, 1f, -0.87f)
                close()
                moveToRelative(1.4f, 2.21f)
                curveToRelative(0.37f, -0.33f, 0.6f, -0.8f, 0.6f, -1.33f)
                curveTo(10f, 5.3f, 9.06f, 4.5f, 8f, 4.5f)
                reflectiveCurveToRelative(-2f, 0.8f, -2f, 1.88f)
                curveToRelative(0f, 0.53f, 0.23f, 1f, 0.6f, 1.33f)
                curveToRelative(-0.51f, 0.39f, -0.85f, 0.98f, -0.85f, 1.67f)
                curveToRelative(0f, 1.2f, 1.04f, 2.12f, 2.25f, 2.12f)
                curveToRelative(1.2f, 0f, 2.25f, -0.92f, 2.25f, -2.13f)
                curveToRelative(0f, -0.68f, -0.34f, -1.27f, -0.85f, -1.66f)
                close()
                moveTo(8f, 8.25f)
                curveToRelative(0.73f, 0f, 1.25f, 0.54f, 1.25f, 1.13f)
                curveToRelative(0f, 0.58f, -0.52f, 1.12f, -1.25f, 1.12f)
                reflectiveCurveToRelative(-1.25f, -0.54f, -1.25f, -1.13f)
                curveToRelative(0f, -0.58f, 0.52f, -1.12f, 1.25f, -1.12f)
                close()
            }
        }.build()
        return _NumberCircle816!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle816: ImageVector? = null
