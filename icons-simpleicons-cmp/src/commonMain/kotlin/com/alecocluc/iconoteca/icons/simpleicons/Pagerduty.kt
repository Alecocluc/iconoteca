package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pagerduty: ImageVector
    get() {
        if (_Pagerduty != null) {
            return _Pagerduty!!
        }
        _Pagerduty = ImageVector.Builder(
            name = "Pagerduty",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.965f, 1.18f)
                curveTo(15.085f, 0.164f, 13.769f, 0f, 10.683f, 0f)
                horizontalLineTo(3.73f)
                verticalLineToRelative(14.55f)
                horizontalLineToRelative(6.926f)
                curveToRelative(2.743f, 0f, 4.8f, -0.164f, 6.61f, -1.37f)
                curveToRelative(1.975f, -1.303f, 3.004f, -3.484f, 3.004f, -6.007f)
                curveToRelative(0f, -2.716f, -1.262f, -4.896f, -3.305f, -5.994f)
                close()
                moveToRelative(-5.5f, 10.326f)
                horizontalLineToRelative(-4.21f)
                verticalLineTo(3.113f)
                lineToRelative(3.977f, -0.027f)
                curveToRelative(3.62f, -0.028f, 5.43f, 1.234f, 5.43f, 4.128f)
                curveToRelative(0f, 3.113f, -2.248f, 4.292f, -5.197f, 4.292f)
                close()
                moveTo(3.73f, 17.61f)
                horizontalLineToRelative(3.525f)
                verticalLineTo(24f)
                horizontalLineTo(3.73f)
                close()
            }
        }.build()
        return _Pagerduty!!
    }

@Suppress("ObjectPropertyName")
private var _Pagerduty: ImageVector? = null
