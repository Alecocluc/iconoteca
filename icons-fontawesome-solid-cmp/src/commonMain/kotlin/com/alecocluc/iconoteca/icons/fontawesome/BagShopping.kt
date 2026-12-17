package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BagShopping: ImageVector
    get() {
        if (_BagShopping != null) {
            return _BagShopping!!
        }
        _BagShopping = ImageVector.Builder(
            name = "BagShopping",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 80f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                reflectiveCurveToRelative(64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 48f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -48f)
                close()
                moveToRelative(-48f, 48f)
                lineToRelative(-64f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineTo(0f, 384f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(256f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -208f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -61.9f, -50.1f, -112f, -112f, -112f)
                reflectiveCurveTo(112f, 18.1f, 112f, 80f)
                lineToRelative(0f, 48f)
                close()
                moveToRelative(24f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveToRelative(152f, 24f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
            }
        }.build()
        return _BagShopping!!
    }

@Suppress("ObjectPropertyName")
private var _BagShopping: ImageVector? = null
