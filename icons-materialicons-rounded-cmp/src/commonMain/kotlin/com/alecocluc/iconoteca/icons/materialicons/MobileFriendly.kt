package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MobileFriendly: ImageVector
    get() {
        if (_MobileFriendly != null) {
            return _MobileFriendly!!
        }
        _MobileFriendly = ImageVector.Builder(
            name = "MobileFriendly",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 1f)
                horizontalLineTo(9f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(16f)
                horizontalLineTo(9f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(7.01f, 13.47f)
                lineToRelative(-1.92f, -1.92f)
                curveToRelative(-0.35f, -0.35f, -0.92f, -0.35f, -1.27f, 0f)
                reflectiveCurveToRelative(-0.35f, 0.92f, 0f, 1.27f)
                lineToRelative(2.47f, 2.47f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(5.85f, -5.85f)
                curveToRelative(0.35f, -0.35f, 0.35f, -0.92f, 0f, -1.27f)
                reflectiveCurveToRelative(-0.92f, -0.35f, -1.27f, 0f)
                lineToRelative(-5.27f, 5.3f)
                close()
            }
        }.build()
        return _MobileFriendly!!
    }

@Suppress("ObjectPropertyName")
private var _MobileFriendly: ImageVector? = null
