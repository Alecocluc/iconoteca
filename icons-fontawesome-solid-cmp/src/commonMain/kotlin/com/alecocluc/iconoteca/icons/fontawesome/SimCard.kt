package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SimCard: ImageVector
    get() {
        if (_SimCard != null) {
            return _SimCard!!
        }
        _SimCard = ImageVector.Builder(
            name = "SimCard",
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
                lineTo(258.7f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(365.3f, 80f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(384f, 448f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
                moveTo(96f, 256f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 40f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -72f)
                lineToRelative(-96f, 0f)
                close()
                moveTo(64f, 416f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -72f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, 40f)
                close()
                moveToRelative(256f, 0f)
                lineToRelative(0f, -40f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 72f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                close()
                moveToRelative(0f, -128f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 72f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, -40f)
                close()
            }
        }.build()
        return _SimCard!!
    }

@Suppress("ObjectPropertyName")
private var _SimCard: ImageVector? = null
