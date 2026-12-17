package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ChildFriendly: ImageVector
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
            ) {
                moveTo(13f, 3.08f)
                verticalLineTo(10f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, -6.86f, -7.92f)
                curveToRelative(-0.6f, -0.09f, -1.14f, 0.39f, -1.14f, 1f)
                close()
                moveToRelative(6.32f, 12.81f)
                arcTo(7.948f, 7.948f, 0f, false, false, 21f, 11f)
                horizontalLineTo(6.44f)
                lineToRelative(-0.68f, -1.43f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, -0.9f, -0.57f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1.22f)
                reflectiveCurveToRelative(1.89f, 4.07f, 2.12f, 4.42f)
                arcToRelative(3.505f, 3.505f, 0f, false, false, -1.74f, 3.94f)
                curveToRelative(0.3f, 1.26f, 1.34f, 2.27f, 2.6f, 2.55f)
                curveToRelative(2.1f, 0.46f, 3.98f, -0.96f, 4.25f, -2.91f)
                horizontalLineToRelative(2.08f)
                arcToRelative(3.498f, 3.498f, 0f, false, false, 4.22f, 2.92f)
                arcToRelative(3.493f, 3.493f, 0f, false, false, 2.63f, -2.53f)
                curveToRelative(0.35f, -1.39f, -0.14f, -2.68f, -1.06f, -3.5f)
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
            }
        }.build()
        return _ChildFriendly!!
    }

@Suppress("ObjectPropertyName")
private var _ChildFriendly: ImageVector? = null
