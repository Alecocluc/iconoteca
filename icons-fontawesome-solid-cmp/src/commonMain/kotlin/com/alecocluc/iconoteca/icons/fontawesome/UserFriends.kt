package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserFriends: ImageVector
    get() {
        if (_UserFriends != null) {
            return _UserFriends!!
        }
        _UserFriends = ImageVector.Builder(
            name = "UserFriends",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 128f)
                arcToRelative(112f, 112f, 0f, true, true, 224f, 0f)
                arcToRelative(112f, 112f, 0f, true, true, -224f, 0f)
                close()
                moveTo(0f, 464f)
                curveToRelative(0f, -97.2f, 78.8f, -176f, 176f, -176f)
                reflectiveCurveToRelative(176f, 78.8f, 176f, 176f)
                lineToRelative(0f, 6f)
                curveToRelative(0f, 23.2f, -18.8f, 42f, -42f, 42f)
                lineTo(42f, 512f)
                curveToRelative(-23.2f, 0f, -42f, -18.8f, -42f, -42f)
                lineToRelative(0f, -6f)
                close()
                moveTo(432f, 64f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                close()
                moveToRelative(0f, 240f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                lineToRelative(0f, 22.4f)
                curveToRelative(0f, 23f, -18.6f, 41.6f, -41.6f, 41.6f)
                lineToRelative(-144.8f, 0f)
                curveToRelative(6.6f, -12.5f, 10.4f, -26.8f, 10.4f, -42f)
                lineToRelative(0f, -6f)
                curveToRelative(0f, -51.5f, -17.4f, -98.9f, -46.5f, -136.7f)
                curveToRelative(22.6f, -14.7f, 49.6f, -23.3f, 78.5f, -23.3f)
                close()
            }
        }.build()
        return _UserFriends!!
    }

@Suppress("ObjectPropertyName")
private var _UserFriends: ImageVector? = null
