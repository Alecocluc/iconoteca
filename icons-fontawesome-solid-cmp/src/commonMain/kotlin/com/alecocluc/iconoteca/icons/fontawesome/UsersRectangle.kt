package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UsersRectangle: ImageVector
    get() {
        if (_UsersRectangle != null) {
            return _UsersRectangle!!
        }
        _UsersRectangle = ImageVector.Builder(
            name = "UsersRectangle",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(448f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveToRelative(224f, 72f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                close()
                moveToRelative(0f, 152f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineToRelative(-144f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                close()
                moveToRelative(96f, -64f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveTo(168f, 272.3f)
                curveToRelative(-15.2f, 22.8f, -24f, 50.2f, -24f, 79.7f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 8.4f, 1.4f, 16.5f, 4.1f, 24f)
                lineToRelative(-46.8f, 0f)
                curveTo(89.6f, 400f, 80f, 390.4f, 80f, 378.7f)
                lineTo(80f, 368f)
                curveToRelative(0f, -50.3f, 38.7f, -91.6f, 88f, -95.7f)
                close()
                moveTo(427.9f, 400f)
                curveToRelative(2.7f, -7.5f, 4.1f, -15.6f, 4.1f, -24f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -29.5f, -8.8f, -56.9f, -24f, -79.7f)
                curveToRelative(49.3f, 4.1f, 88f, 45.3f, 88f, 95.7f)
                lineToRelative(0f, 10.7f)
                curveToRelative(0f, 11.8f, -9.6f, 21.3f, -21.3f, 21.3f)
                lineToRelative(-46.8f, 0f)
                close()
                moveTo(96f, 192f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
            }
        }.build()
        return _UsersRectangle!!
    }

@Suppress("ObjectPropertyName")
private var _UsersRectangle: ImageVector? = null
