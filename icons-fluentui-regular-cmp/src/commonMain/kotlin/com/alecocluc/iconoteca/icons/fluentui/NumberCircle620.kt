package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle620: ImageVector
    get() {
        if (_NumberCircle620 != null) {
            return _NumberCircle620!!
        }
        _NumberCircle620 = ImageVector.Builder(
            name = "NumberCircle620",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(-8f, 7f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, -0.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                curveToRelative(1.2f, 0f, 2f, -0.88f, 2f, -2f)
                reflectiveCurveToRelative(-0.8f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, -2.43f, -1.04f)
                curveTo(6.89f, 12.71f, 6.5f, 11.58f, 6.5f, 10f)
                curveToRelative(0f, -1.17f, 0.26f, -2.28f, 0.84f, -3.11f)
                arcTo(3.12f, 3.12f, 0f, false, true, 10f, 5.5f)
                curveToRelative(1.62f, 0f, 2.42f, 1.1f, 2.68f, 1.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.87f, 0.5f)
                arcTo(2.02f, 2.02f, 0f, false, false, 10f, 6.5f)
                curveToRelative(-0.83f, 0f, -1.43f, 0.36f, -1.84f, 0.96f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -0.66f, 2.38f)
                arcTo(3f, 3f, 0f, false, true, 10f, 8.5f)
                curveToRelative(1.8f, 0f, 3f, 1.36f, 3f, 3f)
                reflectiveCurveToRelative(-1.2f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _NumberCircle620!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle620: ImageVector? = null
