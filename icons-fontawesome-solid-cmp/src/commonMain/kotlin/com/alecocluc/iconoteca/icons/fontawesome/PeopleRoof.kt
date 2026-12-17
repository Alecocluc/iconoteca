package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PeopleRoof: ImageVector
    get() {
        if (_PeopleRoof != null) {
            return _PeopleRoof!!
        }
        _PeopleRoof = ImageVector.Builder(
            name = "PeopleRoof",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(302.3f, -12.6f)
                curveToRelative(-9f, -4.5f, -19.6f, -4.5f, -28.6f, 0f)
                lineToRelative(-256f, 128f)
                curveTo(1.9f, 123.3f, -4.5f, 142.5f, 3.4f, 158.3f)
                reflectiveCurveToRelative(27.1f, 22.2f, 42.9f, 14.3f)
                lineTo(288f, 51.8f)
                lineTo(529.7f, 172.6f)
                curveToRelative(15.8f, 7.9f, 35f, 1.5f, 42.9f, -14.3f)
                reflectiveCurveToRelative(1.5f, -35f, -14.3f, -42.9f)
                lineToRelative(-256f, -128f)
                close()
                moveTo(288f, 272f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, -112f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, 112f)
                close()
                moveToRelative(0f, 48f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                close()
                moveTo(160f, 256f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
                moveToRelative(352f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
                moveTo(112f, 336f)
                curveToRelative(-44.2f, 0f, -80f, 35.8f, -80f, 80f)
                lineToRelative(0f, 33.1f)
                curveToRelative(0f, 17f, 13.8f, 30.9f, 30.9f, 30.9f)
                lineToRelative(87.8f, 0f)
                curveToRelative(-4.3f, -9.8f, -6.7f, -20.6f, -6.7f, -32f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -18.4f, 3.5f, -36f, 9.8f, -52.2f)
                curveToRelative(-12.2f, -7.5f, -26.5f, -11.8f, -41.8f, -11.8f)
                close()
                moveTo(425.4f, 480f)
                lineToRelative(87.8f, 0f)
                curveToRelative(17f, 0f, 30.9f, -13.8f, 30.9f, -30.9f)
                lineToRelative(0f, -33.1f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                curveToRelative(-15.3f, 0f, -29.6f, 4.3f, -41.8f, 11.8f)
                curveToRelative(6.3f, 16.2f, 9.8f, 33.8f, 9.8f, 52.2f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 11.4f, -2.4f, 22.2f, -6.7f, 32f)
                close()
            }
        }.build()
        return _PeopleRoof!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleRoof: ImageVector? = null
