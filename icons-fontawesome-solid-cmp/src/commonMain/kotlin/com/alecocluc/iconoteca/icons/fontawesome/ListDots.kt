package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ListDots: ImageVector
    get() {
        if (_ListDots != null) {
            return _ListDots!!
        }
        _ListDots = ImageVector.Builder(
            name = "ListDots",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 144f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                close()
                moveTo(192f, 64f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(192f, 64f)
                close()
                moveToRelative(0f, 160f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-288f, 0f)
                close()
                moveToRelative(0f, 160f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-288f, 0f)
                close()
                moveTo(48f, 464f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                close()
                moveTo(96f, 256f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
            }
        }.build()
        return _ListDots!!
    }

@Suppress("ObjectPropertyName")
private var _ListDots: ImageVector? = null
