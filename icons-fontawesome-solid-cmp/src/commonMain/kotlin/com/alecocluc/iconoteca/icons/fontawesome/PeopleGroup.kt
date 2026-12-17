package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PeopleGroup: ImageVector
    get() {
        if (_PeopleGroup != null) {
            return _PeopleGroup!!
        }
        _PeopleGroup = ImageVector.Builder(
            name = "PeopleGroup",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                close()
                moveToRelative(96f, 312f)
                curveToRelative(0f, 25f, -12.7f, 47f, -32f, 59.9f)
                lineToRelative(0f, 92.1f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-32f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -92.1f)
                curveTo(172.7f, 359f, 160f, 337f, 160f, 312f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                lineToRelative(0f, 40f)
                close()
                moveTo(96f, 32f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                close()
                moveToRelative(16f, 240f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 32.5f, 12.1f, 62.1f, 32f, 84.7f)
                lineToRelative(0f, 75.3f)
                curveToRelative(0f, 1.2f, 0f, 2.5f, 0.1f, 3.7f)
                curveToRelative(-8.5f, 7.6f, -19.7f, 12.3f, -32.1f, 12.3f)
                lineToRelative(-32f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -56.6f)
                curveTo(12.9f, 364.4f, 0f, 343.7f, 0f, 320f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                curveToRelative(12.7f, 0f, 24.8f, 2.5f, 35.9f, 6.9f)
                curveToRelative(-12.6f, 21.4f, -19.9f, 46.4f, -19.9f, 73.1f)
                close()
                moveTo(368f, 464f)
                lineToRelative(0f, -75.3f)
                curveToRelative(19.9f, -22.5f, 32f, -52.2f, 32f, -84.7f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -26.7f, -7.3f, -51.6f, -19.9f, -73.1f)
                curveToRelative(11.1f, -4.5f, 23.2f, -6.9f, 35.9f, -6.9f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 23.7f, -12.9f, 44.4f, -32f, 55.4f)
                lineToRelative(0f, 56.6f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-32f, 0f)
                curveToRelative(-12.3f, 0f, -23.6f, -4.6f, -32.1f, -12.3f)
                curveToRelative(0f, -1.2f, 0.1f, -2.5f, 0.1f, -3.7f)
                close()
                moveTo(416f, 32f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                close()
            }
        }.build()
        return _PeopleGroup!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleGroup: ImageVector? = null
