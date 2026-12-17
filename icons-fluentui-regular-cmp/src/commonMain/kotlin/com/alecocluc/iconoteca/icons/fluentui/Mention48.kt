package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mention48: ImageVector
    get() {
        if (_Mention48 != null) {
            return _Mention48!!
        }
        _Mention48 = ImageVector.Builder(
            name = "Mention48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                curveToRelative(0f, 5.65f, -2.73f, 7.6f, -4.72f, 7.56f)
                curveTo(34.73f, 31.52f, 32f, 29.38f, 32f, 24f)
                verticalLineToRelative(-8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(1.83f)
                arcTo(8.52f, 8.52f, 0f, false, false, 23f, 14f)
                curveToRelative(-5.1f, 0f, -9f, 4.62f, -9f, 10f)
                reflectiveCurveToRelative(3.9f, 10f, 9f, 10f)
                arcToRelative(8.76f, 8.76f, 0f, false, false, 7.55f, -4.56f)
                curveToRelative(1.28f, 2.88f, 3.58f, 4.57f, 6.17f, 4.62f)
                curveTo(40.73f, 34.15f, 44f, 30.35f, 44f, 24f)
                arcToRelative(20f, 20f, 0f, true, false, -12.8f, 18.66f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -0.9f, -2.33f)
                arcTo(17.5f, 17.5f, 0f, false, true, 6.5f, 24f)
                close()
                moveToRelative(23f, 0f)
                curveToRelative(0f, 4.29f, -3.05f, 7.5f, -6.5f, 7.5f)
                reflectiveCurveToRelative(-6.5f, -3.21f, -6.5f, -7.5f)
                reflectiveCurveToRelative(3.05f, -7.5f, 6.5f, -7.5f)
                reflectiveCurveToRelative(6.5f, 3.21f, 6.5f, 7.5f)
                close()
            }
        }.build()
        return _Mention48!!
    }

@Suppress("ObjectPropertyName")
private var _Mention48: ImageVector? = null
