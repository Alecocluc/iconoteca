package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FollowTheSigns: ImageVector
    get() {
        if (_FollowTheSigns != null) {
            return _FollowTheSigns!!
        }
        _FollowTheSigns = ImageVector.Builder(
            name = "FollowTheSigns",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 5.5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveTo(5.75f, 8.9f)
                lineTo(3.23f, 21.81f)
                curveToRelative(-0.12f, 0.62f, 0.35f, 1.19f, 0.98f, 1.19f)
                horizontalLineToRelative(0.09f)
                curveToRelative(0.47f, 0f, 0.88f, -0.33f, 0.98f, -0.79f)
                lineTo(6.85f, 15f)
                lineTo(9f, 17f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-6.14f)
                curveToRelative(0f, -0.27f, -0.11f, -0.52f, -0.29f, -0.71f)
                lineTo(8.95f, 13.4f)
                lineToRelative(0.6f, -3f)
                arcToRelative(6.967f, 6.967f, 0f, false, false, 4.31f, 2.51f)
                curveToRelative(0.6f, 0.1f, 1.14f, -0.39f, 1.14f, -1f)
                curveToRelative(0f, -0.49f, -0.36f, -0.9f, -0.84f, -0.98f)
                arcToRelative(5.14f, 5.14f, 0f, false, true, -3.51f, -2.38f)
                lineToRelative(-0.95f, -1.6f)
                curveTo(9.35f, 6.35f, 8.7f, 6f, 8f, 6f)
                curveToRelative(-0.25f, 0f, -0.5f, 0.05f, -0.75f, 0.15f)
                lineToRelative(-4.63f, 1.9f)
                curveToRelative(-0.37f, 0.15f, -0.62f, 0.52f, -0.62f, 0.92f)
                verticalLineTo(12f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(9.65f)
                lineToRelative(1.75f, -0.75f)
                moveTo(21f, 2f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2.75f)
                verticalLineToRelative(13.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(9f)
                horizontalLineTo(21f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-0.85f, 3.85f)
                lineToRelative(-1.28f, 1.29f)
                curveToRelative(-0.31f, 0.32f, -0.85f, 0.09f, -0.85f, -0.35f)
                verticalLineToRelative(-0.54f)
                horizontalLineToRelative(-2.76f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.76f)
                verticalLineToRelative(-0.54f)
                curveToRelative(0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.35f)
                lineToRelative(1.28f, 1.29f)
                curveToRelative(0.19f, 0.19f, 0.19f, 0.51f, 0f, 0.7f)
                close()
            }
        }.build()
        return _FollowTheSigns!!
    }

@Suppress("ObjectPropertyName")
private var _FollowTheSigns: ImageVector? = null
