package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mention48: ImageVector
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
                moveTo(7f, 24f)
                arcToRelative(17f, 17f, 0f, false, true, 34f, 0f)
                curveToRelative(0f, 5.14f, -2.63f, 7.01f, -4.52f, 7.03f)
                curveTo(34.64f, 31.05f, 32f, 29.28f, 32f, 24f)
                verticalLineToRelative(-8.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(1.04f)
                arcTo(8.42f, 8.42f, 0f, false, false, 23f, 14f)
                curveToRelative(-5.14f, 0f, -9f, 4.66f, -9f, 10f)
                reflectiveCurveToRelative(3.86f, 10f, 9f, 10f)
                arcToRelative(8.68f, 8.68f, 0f, false, false, 7.27f, -4.1f)
                curveToRelative(1.35f, 2.65f, 3.64f, 4.16f, 6.25f, 4.13f)
                curveTo(40.63f, 34f, 44f, 30.11f, 44f, 24f)
                arcToRelative(20f, 20f, 0f, true, false, -12.97f, 18.73f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.06f, -2.8f)
                arcTo(17f, 17f, 0f, false, true, 7f, 24f)
                close()
                moveToRelative(22f, 0f)
                curveToRelative(0f, 4.05f, -2.86f, 7f, -6f, 7f)
                reflectiveCurveToRelative(-6f, -2.95f, -6f, -7f)
                reflectiveCurveToRelative(2.86f, -7f, 6f, -7f)
                reflectiveCurveToRelative(6f, 2.95f, 6f, 7f)
                close()
            }
        }.build()
        return _Mention48!!
    }

@Suppress("ObjectPropertyName")
private var _Mention48: ImageVector? = null
