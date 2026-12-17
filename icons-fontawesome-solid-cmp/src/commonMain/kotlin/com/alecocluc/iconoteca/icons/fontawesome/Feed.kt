package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Feed: ImageVector
    get() {
        if (_Feed != null) {
            return _Feed!!
        }
        _Feed = ImageVector.Builder(
            name = "Feed",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                curveToRelative(229.8f, 0f, 416f, 186.2f, 416f, 416f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                curveTo(384f, 253.6f, 226.4f, 96f, 32f, 96f)
                curveTo(14.3f, 96f, 0f, 81.7f, 0f, 64f)
                close()
                moveTo(0f, 416f)
                arcToRelative(64f, 64f, 0f, true, true, 128f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, -128f, 0f)
                close()
                moveTo(32f, 160f)
                curveToRelative(159.1f, 0f, 288f, 128.9f, 288f, 288f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                curveToRelative(0f, -123.7f, -100.3f, -224f, -224f, -224f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _Feed!!
    }

@Suppress("ObjectPropertyName")
private var _Feed: ImageVector? = null
