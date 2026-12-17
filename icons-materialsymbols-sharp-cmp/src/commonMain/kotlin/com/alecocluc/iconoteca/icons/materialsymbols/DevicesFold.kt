package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DevicesFold: ImageVector
    get() {
        if (_DevicesFold != null) {
            return _DevicesFold!!
        }
        _DevicesFold = ImageVector.Builder(
            name = "DevicesFold",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(410f, 840f)
                lineTo(410f, 116f)
                lineTo(670f, 2f)
                lineTo(670f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 840f)
                lineTo(410f, 840f)
                close()
                moveTo(470f, 744f)
                lineTo(610f, 684f)
                lineTo(610f, 95f)
                lineTo(470f, 155f)
                lineTo(470f, 744f)
                close()
                moveTo(537f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 180f)
                lineTo(670f, 180f)
                lineTo(670f, 724f)
                lineTo(537f, 780f)
                close()
                moveTo(470f, 744f)
                lineTo(470f, 155f)
                lineTo(470f, 744f)
                close()
                moveTo(80f, 180f)
                lineTo(80f, 120f)
                lineTo(140f, 120f)
                lineTo(140f, 180f)
                lineTo(80f, 180f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(140f, 780f)
                lineTo(140f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(80f, 675f)
                lineTo(80f, 615f)
                lineTo(140f, 615f)
                lineTo(140f, 675f)
                lineTo(80f, 675f)
                close()
                moveTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(140f, 450f)
                lineTo(140f, 510f)
                lineTo(80f, 510f)
                close()
                moveTo(80f, 345f)
                lineTo(80f, 285f)
                lineTo(140f, 285f)
                lineTo(140f, 345f)
                lineTo(80f, 345f)
                close()
                moveTo(245f, 180f)
                lineTo(245f, 120f)
                lineTo(305f, 120f)
                lineTo(305f, 180f)
                lineTo(245f, 180f)
                close()
                moveTo(245f, 840f)
                lineTo(245f, 780f)
                lineTo(305f, 780f)
                lineTo(305f, 840f)
                lineTo(245f, 840f)
                close()
            }
        }.build()
        return _DevicesFold!!
    }

@Suppress("ObjectPropertyName")
private var _DevicesFold: ImageVector? = null
