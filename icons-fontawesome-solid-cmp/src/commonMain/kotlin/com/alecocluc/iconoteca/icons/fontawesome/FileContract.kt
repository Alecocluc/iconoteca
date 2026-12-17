package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileContract: ImageVector
    get() {
        if (_FileContract != null) {
            return _FileContract!!
        }
        _FileContract = ImageVector.Builder(
            name = "FileContract",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(213.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(365.3f, 125.3f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(384f, 448f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
                moveToRelative(208f, -5.5f)
                lineToRelative(0f, 93.5f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineTo(325.5f, 176f)
                lineTo(208f, 58.5f)
                close()
                moveTo(88f, 64f)
                curveTo(74.7f, 64f, 64f, 74.7f, 64f, 88f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(88f, 64f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                close()
                moveToRelative(70.3f, 160f)
                curveToRelative(-11.3f, 0f, -21.9f, 5.1f, -28.9f, 13.9f)
                lineTo(69.3f, 409f)
                curveToRelative(-8.3f, 10.3f, -6.6f, 25.5f, 3.7f, 33.7f)
                reflectiveCurveToRelative(25.5f, 6.6f, 33.7f, -3.8f)
                lineToRelative(47.1f, -58.8f)
                lineToRelative(15.2f, 50.7f)
                curveToRelative(3f, 10.2f, 12.4f, 17.1f, 23f, 17.1f)
                lineToRelative(104f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-86.1f, 0f)
                lineToRelative(-16.1f, -53.6f)
                curveToRelative(-4.7f, -15.7f, -19.1f, -26.4f, -35.5f, -26.4f)
                close()
            }
        }.build()
        return _FileContract!!
    }

@Suppress("ObjectPropertyName")
private var _FileContract: ImageVector? = null
