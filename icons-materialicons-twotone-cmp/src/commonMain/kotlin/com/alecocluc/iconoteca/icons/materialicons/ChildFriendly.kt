package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ChildFriendly: ImageVector
    get() {
        if (_ChildFriendly != null) {
            return _ChildFriendly!!
        }
        _ChildFriendly = ImageVector.Builder(
            name = "ChildFriendly",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15f, 4.34f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.66f)
                arcTo(6.082f, 6.082f, 0f, false, false, 15f, 4.34f)
                close()
                moveTo(8.04f, 14.36f)
                lineToRelative(0.44f, 0.67f)
                curveToRelative(1.19f, 0.16f, 2.19f, 0.92f, 2.68f, 1.97f)
                horizontalLineToRelative(2.68f)
                arcToRelative(3.505f, 3.505f, 0f, false, true, 3.62f, -1.97f)
                lineToRelative(0.29f, -0.37f)
                curveToRelative(0.4f, -0.51f, 0.7f, -1.07f, 0.92f, -1.66f)
                horizontalLineTo(7.37f)
                curveToRelative(0.32f, 0.67f, 0.57f, 1.19f, 0.67f, 1.36f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                curveToRelative(0f, -4.42f, -3.58f, -8f, -8f, -8f)
                close()
                moveToRelative(2f, 6f)
                verticalLineTo(4.34f)
                curveToRelative(1.7f, 0.6f, 3.05f, 1.95f, 3.66f, 3.66f)
                horizontalLineTo(15f)
                close()
                moveToRelative(-8.56f, 3f)
                lineToRelative(-0.95f, -2f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.22f)
                reflectiveCurveToRelative(1.89f, 4.07f, 2.12f, 4.42f)
                curveToRelative(-1.1f, 0.59f, -1.84f, 1.75f, -1.84f, 3.08f)
                curveTo(4.5f, 20.43f, 6.07f, 22f, 8f, 22f)
                curveToRelative(1.76f, 0f, 3.22f, -1.3f, 3.46f, -3f)
                horizontalLineToRelative(2.08f)
                curveToRelative(0.24f, 1.7f, 1.7f, 3f, 3.46f, 3f)
                curveToRelative(1.93f, 0f, 3.5f, -1.57f, 3.5f, -3.5f)
                curveToRelative(0f, -1.04f, -0.46f, -1.97f, -1.18f, -2.61f)
                arcTo(7.948f, 7.948f, 0f, false, false, 21f, 11f)
                horizontalLineTo(6.44f)
                close()
                moveTo(8f, 20f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(7.17f, 17f, 8f, 17f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(8.83f, 20f, 8f, 20f)
                close()
                moveToRelative(9f, 0f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(16.17f, 17f, 17f, 17f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(17.83f, 20f, 17f, 20f)
                close()
                moveToRelative(0.74f, -5.34f)
                lineToRelative(-0.29f, 0.37f)
                arcTo(3.505f, 3.505f, 0f, false, false, 13.84f, 17f)
                horizontalLineToRelative(-2.68f)
                curveToRelative(-0.5f, -1.04f, -1.5f, -1.8f, -2.68f, -1.97f)
                lineToRelative(-0.44f, -0.67f)
                curveToRelative(-0.1f, -0.17f, -0.34f, -0.69f, -0.67f, -1.36f)
                horizontalLineToRelative(11.29f)
                curveToRelative(-0.21f, 0.59f, -0.52f, 1.15f, -0.92f, 1.66f)
                close()
            }
        }.build()
        return _ChildFriendly!!
    }

@Suppress("ObjectPropertyName")
private var _ChildFriendly: ImageVector? = null
