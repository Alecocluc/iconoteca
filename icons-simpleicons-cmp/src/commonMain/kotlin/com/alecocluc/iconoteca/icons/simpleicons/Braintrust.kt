package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Braintrust: ImageVector
    get() {
        if (_Braintrust != null) {
            return _Braintrust!!
        }
        _Braintrust = ImageVector.Builder(
            name = "Braintrust",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 12.002f)
                curveTo(0f, 5.372f, 5.374f, -0.002f, 12.001f, -0.002f)
                curveTo(18.626f, -0.002f, 24f, 5.372f, 24f, 12.002f)
                curveToRelative(0f, 6.625f, -5.374f, 12f, -11.999f, 12f)
                horizontalLineToRelative(-9.98f)
                arcToRelative(2.01f, 2.01f, 0f, false, true, -2.013f, -2.013f)
                verticalLineTo(12.01f)
                close()
                moveToRelative(0f, 0f)
            }
        }.build()
        return _Braintrust!!
    }

@Suppress("ObjectPropertyName")
private var _Braintrust: ImageVector? = null
