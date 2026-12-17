package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BorderNone: ImageVector
    get() {
        if (_BorderNone != null) {
            return _BorderNone!!
        }
        _BorderNone = ImageVector.Builder(
            name = "BorderNone",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 416f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                close()
                moveTo(160f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveTo(288f, 416f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                close()
                moveTo(160f, 480f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                close()
                moveTo(288f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveTo(416f, 480f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                close()
                moveToRelative(0f, -384f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveTo(32f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveTo(416f, 352f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveTo(32f, 160f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveTo(416f, 160f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                close()
            }
        }.build()
        return _BorderNone!!
    }

@Suppress("ObjectPropertyName")
private var _BorderNone: ImageVector? = null
