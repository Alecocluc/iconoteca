package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle920: ImageVector
    get() {
        if (_NumberCircle920 != null) {
            return _NumberCircle920!!
        }
        _NumberCircle920 = ImageVector.Builder(
            name = "NumberCircle920",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 17f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(8f, -7f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-8f, 0.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                curveToRelative(-1.2f, 0f, -2f, 0.88f, -2f, 2f)
                reflectiveCurveToRelative(0.8f, 2f, 2f, 2f)
                close()
                moveToRelative(0f, -5f)
                curveToRelative(0.86f, 0f, 1.76f, 0.29f, 2.43f, 1.04f)
                curveToRelative(0.68f, 0.75f, 1.07f, 1.88f, 1.07f, 3.46f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.84f, 3.11f)
                arcTo(3.12f, 3.12f, 0f, false, true, 10f, 14.5f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, -2.68f, -1.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.87f, -0.5f)
                curveToRelative(0.19f, 0.34f, 0.72f, 1.06f, 1.81f, 1.06f)
                curveToRelative(0.83f, 0f, 1.43f, -0.36f, 1.84f, -0.96f)
                curveToRelative(0.4f, -0.58f, 0.63f, -1.4f, 0.66f, -2.38f)
                arcTo(3f, 3f, 0f, false, true, 10f, 11.5f)
                curveToRelative(-1.8f, 0f, -3f, -1.36f, -3f, -3f)
                reflectiveCurveToRelative(1.2f, -3f, 3f, -3f)
                close()
            }
        }.build()
        return _NumberCircle920!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle920: ImageVector? = null
